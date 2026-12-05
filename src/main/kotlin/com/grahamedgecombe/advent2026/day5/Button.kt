package com.grahamedgecombe.advent2026.day5

sealed interface Button {
    data class Append(val digit: Int) : Button {
        override fun evaluate(value: Int): Int {
            return value * 10 + digit
        }
    }

    data class Multiply(val digit: Int) : Button {
        override fun evaluate(value: Int): Int {
            return value * digit
        }
    }

    data class Divide(val digit: Int) : Button {
        override fun evaluate(value: Int): Int {
            return value / digit
        }
    }

    data class Replace(val old: Char, val new: Char) : Button {
        override fun evaluate(value: Int): Int {
            return value.toString().replace(old, new).toInt()
        }
    }

    object Octal : Button {
        override fun evaluate(value: Int): Int {
            return value.toString(8).toInt()
        }
    }

    object Backspace : Button {
        override fun evaluate(value: Int): Int {
            return value / 10
        }
    }

    fun evaluate(value: Int): Int

    companion object {
        private val APPEND = Regex("\\[(\\d)]")
        private val MUL_DIV = Regex("\\[([*/])(\\d)]")
        private val REPLACE = Regex("\\[(\\d)->(\\d)]")

        fun parse(str: String): Button {
            var m = APPEND.matchEntire(str)
            if (m != null) {
                val (digit) = m.destructured
                return Append(digit.toInt())
            }

            m = MUL_DIV.matchEntire(str)
            if (m != null) {
                val (op, digit) = m.destructured
                return if (op == "*") {
                    Multiply(digit.toInt())
                } else {
                    Divide(digit.toInt())
                }
            }

            m = REPLACE.matchEntire(str)
            if (m != null) {
                val (old, new) = m.destructured
                return Replace(old[0], new[0])
            }

            if (str == "[oct]") {
                return Octal
            } else if (str == "[bksp]") {
                return Backspace
            }

            throw IllegalArgumentException()
        }
    }
}
