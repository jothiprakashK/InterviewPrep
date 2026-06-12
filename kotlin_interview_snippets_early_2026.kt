@file:Suppress("MemberVisibilityCanBePrivate", "unused")

import java.util.ArrayDeque
import java.util.PriorityQueue

// Standalone pure-Kotlin/JVM practice snippets for shared-doc interview drills.
// Android framework classes are intentionally avoided so these can be rehearsed
// without Android Studio.
// When Kotlin tooling is available:
// kotlinc kotlin_interview_snippets_early_2026.kt -include-runtime -d /tmp/kotlin_interview_snippets.jar
// java -jar /tmp/kotlin_interview_snippets.jar

class LruCache<K, V>(private val maxEntries: Int) {
    private val lock = Any()

    private val map = object : LinkedHashMap<K, V>(16, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<K, V>?): Boolean {
            return size > maxEntries
        }
    }

    init {
        require(maxEntries >= 0) { "maxEntries must be non-negative" }
    }

    fun get(key: K): V? = synchronized(lock) {
        map[key]
    }

    fun put(key: K, value: V) = synchronized(lock) {
        if (maxEntries == 0) return@synchronized
        map[key] = value
    }

    fun remove(key: K): V? = synchronized(lock) {
        map.remove(key)
    }

    fun snapshot(): Map<K, V> = synchronized(lock) {
        map.toMap()
    }
}

class SlidingWindowRateLimiter(
    private val maxEvents: Int,
    private val windowMillis: Long,
    private val now: () -> Long
) {
    private val lock = Any()
    private val events = ArrayDeque<Long>()

    init {
        require(maxEvents >= 0) { "maxEvents must be non-negative" }
        require(windowMillis > 0) { "windowMillis must be positive" }
    }

    fun tryAcquire(): Boolean = synchronized(lock) {
        val currentTime = now()
        val cutoff = currentTime - windowMillis
        while (events.isNotEmpty() && events.peekFirst() <= cutoff) {
            events.removeFirst()
        }

        if (events.size >= maxEvents) {
            false
        } else {
            events.addLast(currentTime)
            true
        }
    }
}

data class Cell(val row: Int, val col: Int)

enum class Direction {
    UP, DOWN, LEFT, RIGHT
}

class SnakeGame(
    private val rows: Int,
    private val cols: Int,
    initial: Cell
) {
    private val body = ArrayDeque<Cell>()
    private val occupied = mutableSetOf<Cell>()

    init {
        require(rows > 0 && cols > 0) { "Board must be non-empty" }
        require(initial.row in 0 until rows && initial.col in 0 until cols) {
            "Initial cell must be inside the board"
        }
        body.addFirst(initial)
        occupied.add(initial)
    }

    fun move(direction: Direction, food: Cell?): Boolean {
        val head = body.peekFirst() ?: error("Snake body must never be empty")
        val next = when (direction) {
            Direction.UP -> Cell(head.row - 1, head.col)
            Direction.DOWN -> Cell(head.row + 1, head.col)
            Direction.LEFT -> Cell(head.row, head.col - 1)
            Direction.RIGHT -> Cell(head.row, head.col + 1)
        }

        if (next.row !in 0 until rows || next.col !in 0 until cols) return false

        val grows = next == food
        if (!grows) {
            val tail = body.removeLast()
            occupied.remove(tail)
        }

        if (next in occupied) return false

        body.addFirst(next)
        occupied.add(next)
        return true
    }

    fun bodySnapshot(): List<Cell> = body.toList()
}

fun normalizeSpaces(value: String): String {
    val result = StringBuilder()
    var pendingSpace = false

    for (char in value) {
        if (char.isWhitespace()) {
            if (result.isNotEmpty()) pendingSpace = true
        } else {
            if (pendingSpace) {
                result.append(' ')
                pendingSpace = false
            }
            result.append(char)
        }
    }

    return result.toString()
}

fun fastPow(base: Double, exponent: Int): Double {
    var currentBase = base
    var power = exponent.toLong()

    if (power < 0) {
        currentBase = 1.0 / currentBase
        power = -power
    }

    var result = 1.0
    while (power > 0) {
        if ((power and 1L) == 1L) result *= currentBase
        currentBase *= currentBase
        power = power shr 1
    }
    return result
}

data class Person(val name: String, val age: Int)

fun sortPeopleByAge(people: List<Person>): List<Person> {
    return people.sortedWith(compareBy<Person> { it.age }.thenBy { it.name })
}

fun sortPeopleByAgeCounting(people: List<Person>, maxAge: Int = 130): List<Person> {
    require(maxAge >= 0) { "maxAge must be non-negative" }
    val buckets = Array(maxAge + 1) { mutableListOf<Person>() }

    for (person in people) {
        require(person.age in 0..maxAge) { "age out of range: ${person.age}" }
        buckets[person.age].add(person)
    }

    val result = ArrayList<Person>(people.size)
    for (bucket in buckets) result.addAll(bucket)
    return result
}

data class ShardQuery(val shardId: Int, val tokens: List<String>)

fun planShardQueries(query: String, shardCount: Int): List<ShardQuery> {
    require(shardCount > 0) { "shardCount must be positive" }

    val tokens = normalizeSpaces(query)
        .lowercase()
        .split(" ")
        .filter { it.isNotBlank() }
        .distinct()

    val assignments = sortedMapOf<Int, MutableList<String>>()
    for (token in tokens) {
        val shardId = positiveModulo(token.hashCode(), shardCount)
        assignments.getOrPut(shardId) { mutableListOf() }.add(token)
    }

    return assignments.map { (shardId, shardTokens) ->
        ShardQuery(shardId, shardTokens.toList())
    }
}

fun positiveModulo(value: Int, divisor: Int): Int {
    val remainder = value % divisor
    return if (remainder < 0) remainder + divisor else remainder
}

fun twoSum(nums: IntArray, target: Int): IntArray {
    val seen = mutableMapOf<Int, Int>()
    for (index in nums.indices) {
        val complement = target - nums[index]
        val otherIndex = seen[complement]
        if (otherIndex != null) return intArrayOf(otherIndex, index)
        seen[nums[index]] = index
    }
    return intArrayOf()
}

fun groupAnagrams(words: List<String>): List<List<String>> {
    val groups = linkedMapOf<String, MutableList<String>>()
    for (word in words) {
        val chars = word.toCharArray()
        chars.sort()
        val key = chars.concatToString()
        groups.getOrPut(key) { mutableListOf() }.add(word)
    }
    return groups.values.map { it.toList() }
}

fun productExceptSelf(nums: IntArray): IntArray {
    val result = IntArray(nums.size) { 1 }
    var prefix = 1
    for (index in nums.indices) {
        result[index] = prefix
        prefix *= nums[index]
    }

    var suffix = 1
    for (index in nums.indices.reversed()) {
        result[index] *= suffix
        suffix *= nums[index]
    }
    return result
}

fun mergeIntervals(intervals: Array<IntArray>): Array<IntArray> {
    if (intervals.isEmpty()) return emptyArray()
    intervals.sortBy { it[0] }

    val merged = mutableListOf<IntArray>()
    var currentStart = intervals[0][0]
    var currentEnd = intervals[0][1]

    for (index in 1 until intervals.size) {
        val start = intervals[index][0]
        val end = intervals[index][1]
        if (start <= currentEnd) {
            currentEnd = maxOf(currentEnd, end)
        } else {
            merged.add(intArrayOf(currentStart, currentEnd))
            currentStart = start
            currentEnd = end
        }
    }

    merged.add(intArrayOf(currentStart, currentEnd))
    return merged.toTypedArray()
}

fun longestSubstringWithoutRepeatingChars(value: String): Int {
    val lastSeen = mutableMapOf<Char, Int>()
    var left = 0
    var best = 0

    for (right in value.indices) {
        val previous = lastSeen[value[right]]
        if (previous != null && previous >= left) {
            left = previous + 1
        }
        lastSeen[value[right]] = right
        best = maxOf(best, right - left + 1)
    }

    return best
}

data class ListNode(var value: Int, var next: ListNode? = null)

fun reverseList(head: ListNode?): ListNode? {
    var previous: ListNode? = null
    var current = head

    while (current != null) {
        val next = current.next
        current.next = previous
        previous = current
        current = next
    }

    return previous
}

data class TreeNode(
    var value: Int,
    var left: TreeNode? = null,
    var right: TreeNode? = null
)

fun maxDepth(root: TreeNode?): Int {
    if (root == null) return 0
    return 1 + maxOf(maxDepth(root.left), maxDepth(root.right))
}

fun isValidBst(root: TreeNode?): Boolean {
    fun dfs(node: TreeNode?, low: Long, high: Long): Boolean {
        if (node == null) return true
        val value = node.value.toLong()
        if (value <= low || value >= high) return false
        return dfs(node.left, low, value) && dfs(node.right, value, high)
    }

    return dfs(root, Long.MIN_VALUE, Long.MAX_VALUE)
}

fun numIslands(grid: Array<CharArray>): Int {
    if (grid.isEmpty() || grid[0].isEmpty()) return 0
    val rows = grid.size
    val cols = grid[0].size
    var islands = 0
    val directions = intArrayOf(0, 1, 0, -1, 0)

    fun bfs(startRow: Int, startCol: Int) {
        val queue = ArrayDeque<Cell>()
        queue.add(Cell(startRow, startCol))
        grid[startRow][startCol] = '0'

        while (queue.isNotEmpty()) {
            val cell = queue.removeFirst()
            for (index in 0 until 4) {
                val nextRow = cell.row + directions[index]
                val nextCol = cell.col + directions[index + 1]
                if (
                    nextRow in 0 until rows &&
                    nextCol in 0 until cols &&
                    grid[nextRow][nextCol] == '1'
                ) {
                    grid[nextRow][nextCol] = '0'
                    queue.add(Cell(nextRow, nextCol))
                }
            }
        }
    }

    for (row in 0 until rows) {
        for (col in 0 until cols) {
            if (grid[row][col] == '1') {
                islands++
                bfs(row, col)
            }
        }
    }

    return islands
}

class UnionFind(size: Int) {
    private val parent = IntArray(size) { it }
    private val rank = IntArray(size)

    fun find(value: Int): Int {
        if (parent[value] != value) {
            parent[value] = find(parent[value])
        }
        return parent[value]
    }

    fun union(first: Int, second: Int): Boolean {
        var firstRoot = find(first)
        var secondRoot = find(second)
        if (firstRoot == secondRoot) return false

        if (rank[firstRoot] < rank[secondRoot]) {
            val temp = firstRoot
            firstRoot = secondRoot
            secondRoot = temp
        }

        parent[secondRoot] = firstRoot
        if (rank[firstRoot] == rank[secondRoot]) rank[firstRoot]++
        return true
    }
}

fun coinChange(coins: IntArray, amount: Int): Int {
    val unreachable = amount + 1
    val dp = IntArray(amount + 1) { unreachable }
    dp[0] = 0

    for (value in 1..amount) {
        for (coin in coins) {
            if (value >= coin) {
                dp[value] = minOf(dp[value], dp[value - coin] + 1)
            }
        }
    }

    return if (dp[amount] == unreachable) -1 else dp[amount]
}

fun topKFrequent(nums: IntArray, k: Int): IntArray {
    if (k <= 0) return intArrayOf()
    val counts = mutableMapOf<Int, Int>()
    for (num in nums) counts[num] = (counts[num] ?: 0) + 1

    val heap = PriorityQueue<Map.Entry<Int, Int>>(compareBy { it.value })
    for (entry in counts.entries) {
        heap.offer(entry)
        if (heap.size > k) heap.poll()
    }

    val result = IntArray(heap.size)
    for (index in result.indices.reversed()) {
        result[index] = heap.poll().key
    }
    return result
}

fun searchRotated(nums: IntArray, target: Int): Int {
    var left = 0
    var right = nums.lastIndex

    while (left <= right) {
        val mid = left + (right - left) / 2
        if (nums[mid] == target) return mid

        if (nums[left] <= nums[mid]) {
            if (target in nums[left] until nums[mid]) {
                right = mid - 1
            } else {
                left = mid + 1
            }
        } else {
            if (target > nums[mid] && target <= nums[right]) {
                left = mid + 1
            } else {
                right = mid - 1
            }
        }
    }

    return -1
}

fun permutations(value: String): List<String> {
    val chars = value.toCharArray().also { it.sort() }
    val used = BooleanArray(chars.size)
    val path = StringBuilder()
    val result = mutableListOf<String>()

    fun backtrack() {
        if (path.length == chars.size) {
            result.add(path.toString())
            return
        }

        for (index in chars.indices) {
            if (used[index]) continue
            if (index > 0 && chars[index] == chars[index - 1] && !used[index - 1]) continue
            used[index] = true
            path.append(chars[index])
            backtrack()
            path.deleteCharAt(path.lastIndex)
            used[index] = false
        }
    }

    backtrack()
    return result
}

fun subdomainVisits(cpdomains: Array<String>): List<String> {
    val counts = mutableMapOf<String, Int>()

    for (entry in cpdomains) {
        val parts = entry.split(" ")
        if (parts.size != 2) continue
        val count = parts[0].toInt()
        val fragments = parts[1].split(".")

        for (index in fragments.indices) {
            val domain = fragments.subList(index, fragments.size).joinToString(".")
            counts[domain] = (counts[domain] ?: 0) + count
        }
    }

    return counts.map { (domain, count) -> "$count $domain" }
}

fun main() {
    val cache = LruCache<String, Int>(2)
    cache.put("a", 1)
    cache.put("b", 2)
    check(cache.get("a") == 1)
    cache.put("c", 3)
    check(cache.get("b") == null)

    var now = 1_000L
    val limiter = SlidingWindowRateLimiter(maxEvents = 2, windowMillis = 1_000) { now }
    check(limiter.tryAcquire())
    check(limiter.tryAcquire())
    check(!limiter.tryAcquire())
    now = 2_001L
    check(limiter.tryAcquire())

    val snake = SnakeGame(rows = 3, cols = 3, initial = Cell(1, 1))
    check(snake.move(Direction.RIGHT, food = Cell(1, 2)))
    check(!snake.move(Direction.RIGHT, food = null))

    check(normalizeSpaces("  one\t two\nthree  ") == "one two three")
    check(fastPow(2.0, 10) == 1024.0)
    check(fastPow(2.0, -2) == 0.25)

    val people = listOf(Person("B", 30), Person("A", 30), Person("C", 20))
    check(sortPeopleByAge(people).map { it.name } == listOf("C", "A", "B"))
    check(sortPeopleByAgeCounting(people, maxAge = 130).map { it.name } == listOf("C", "B", "A"))
    val plannedTokenCount = planShardQueries("Search search QUERY", shardCount = 3)
        .map { it.tokens.size }
        .sum()
    check(plannedTokenCount == 2)

    check(twoSum(intArrayOf(2, 7, 11, 15), 9).contentEquals(intArrayOf(0, 1)))
    check(productExceptSelf(intArrayOf(1, 2, 3, 4)).contentEquals(intArrayOf(24, 12, 8, 6)))
    check(mergeIntervals(arrayOf(intArrayOf(1, 3), intArrayOf(2, 6))).single().contentEquals(intArrayOf(1, 6)))
    check(longestSubstringWithoutRepeatingChars("abcabcbb") == 3)
    check(isValidBst(TreeNode(2, TreeNode(1), TreeNode(3))))
    check(numIslands(arrayOf(charArrayOf('1', '1'), charArrayOf('0', '1'))) == 1)
    check(coinChange(intArrayOf(1, 2, 5), 11) == 3)
    check(topKFrequent(intArrayOf(1, 1, 1, 2, 2, 3), 2).toSet() == setOf(1, 2))
    check(searchRotated(intArrayOf(4, 5, 6, 7, 0, 1, 2), 0) == 4)
    check(permutations("aab").toSet() == setOf("aab", "aba", "baa"))
    check(subdomainVisits(arrayOf("9001 discuss.leetcode.com")).toSet() == setOf(
        "9001 discuss.leetcode.com",
        "9001 leetcode.com",
        "9001 com"
    ))
}
