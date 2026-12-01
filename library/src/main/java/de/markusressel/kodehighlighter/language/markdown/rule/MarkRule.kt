package de.markusressel.kodehighlighter.language.markdown.rule

import de.markusressel.kodehighlighter.core.rule.LanguageRule
import de.markusressel.kodehighlighter.core.rule.RuleHelper
import de.markusressel.kodehighlighter.core.rule.RuleMatch
import de.markusressel.kodehighlighter.core.rule.TokenType

/**
 * Highlighted text like `==this==`, as with the `pymdownx.mark` extension. Not across a blank line, and not for runs of
 * three or more `=`, like the underline of a setext heading
 */
object MarkRule : LanguageRule {

    override val tokenType = TokenType.HIGHLIGHT

    override fun findMatches(text: CharSequence): List<RuleMatch> {
        return RuleHelper.findRegexMatches(text, PATTERN)
    }

    // the content neither starts nor ends with a space or `=`, holds single `=` and line breaks, but no blank line.
    // Possessive, so it stays linear on long text
    private val PATTERN =
        "(?<!=)==(?![=\\s])[^=\\n]*+(?:(?:=(?!=)|\\n(?![ \\t\\r]*\\n))[^=\\n]*+)*+(?<![=\\s])==(?!=)".toRegex()

}
