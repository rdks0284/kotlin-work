// COMP2850 Portfolio: Week 2
// Function to redact sensitive information in a string

fun redact(fullText: String, redText: String, redCh: Char = 'X'): String {
    return fullText.replace(redText, redCh.toString().repeat(redText.length))
}