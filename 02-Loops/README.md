# Java Loops — Basic to Advanced

Practice module covering for, while, do-while, digit operations, primes, special numbers, nested loops, patterns and number systems. Work through folders in numerical order.

Run an exercise from its folder: `javac ClassName.java` then `java ClassName`. Some exercises use fixed values; others read input using Scanner.

Earlier attempts are kept as `.java.txt` for review, not runnable solutions. Source programs were reorganized and repetitive comments reduced; new practice exercises were added with AI assistance. Compilation is not a guarantee of correctness.

## Exercise index and provenance

- `08-Earlier-Attempts/CompositeNumberAttempt.java.txt` — CT java & if-else.zip
- `08-Earlier-Attempts/CountDigits.java.txt` — CT java & if-else.zip
- `02-Digit-Logic/FirstLastDigitSum.java` — CT java & if-else.zip
- `08-Earlier-Attempts/DivisorCountAttempt.java.txt` — CT java & if-else.zip
- `07-Combined-Challenges/TeamDecisionCount.java` — CT java & if-else.zip
- `04-Special-Numbers/PerfectNumberCheck.java` — CT java & if-else.zip
- `02-Digit-Logic/PalindromeCheck.java` — CT java & if-else.zip
- `08-Earlier-Attempts/LoopCounterAttempt.java.txt` — CT java & if-else.zip
- `08-Earlier-Attempts/CountIncreasesByThree.java.txt` — CT java & if-else.zip
- `02-Digit-Logic/ReverseNumber.java` — CT java & if-else.zip
- `08-Earlier-Attempts/DigitSumTransformationAttempt.java.txt` — CT java & if-else.zip
- `08-Earlier-Attempts/PrimeCheckForAttempt.java.txt` — CT java & if-else.zip
- `03-Divisors-and-Primes/PrimeCheckByDivisorCount.java` — CT java & if-else.zip
- `07-Combined-Challenges/LongWordAbbreviation.java` — CT java & if-else.zip
- `07-Combined-Challenges/CountIncreasingValues.java` — CT java & if-else.zip
- `08-Earlier-Attempts/ArithmeticPossibilityCheck.java.txt` — CT java & if-else.zip
- `03-Divisors-and-Primes/CountDivisors.java` — CT java & if-else.zip
- `01-Loop-Basics/EvenNumbersWithStep.java` — CT java & if-else.zip
- `02-Digit-Logic/PalindromeNumbers.java` — CT java & if-else.zip
- `01-Loop-Basics/CountEvenNumbers.java` — CT java & if-else.zip
- `02-Digit-Logic/ProductOfDigits.java` — CT java & if-else.zip
- `03-Divisors-and-Primes/PrimeNumbersTo100.java` — CT java & if-else.zip
- `07-Combined-Challenges/CountEvenValuesAtLeastTen.java` — CT java & if-else.zip
- `08-Earlier-Attempts/PrimeCheckWhile.java.txt` — CT java & if-else.zip
- `01-Loop-Basics/SumOddNumbers.java` — CT java & if-else.zip
- `08-Earlier-Attempts/PrimePalindromeAttempt.java.txt` — CT java & if-else.zip
- `03-Divisors-and-Primes/PrimeNumbersTo1000.java` — CT java & if-else.zip
- `05-Nested-Loops-and-Patterns/DoubleLetterBVertical.java` — CT java & if-else.zip
- `05-Nested-Loops-and-Patterns/CornerTrianglePattern.java` — CT java & if-else.zip
- `05-Nested-Loops-and-Patterns/HollowPyramidPattern.java` — CT java & if-else.zip
- `08-Earlier-Attempts/HollowTriangleAttempt.java.txt` — CT java & if-else.zip
- `05-Nested-Loops-and-Patterns/DoubleGeometricPatternVertical.java` — CT java & if-else.zip
- `05-Nested-Loops-and-Patterns/HollowSquarePattern.java` — CT java & if-else.zip
- `05-Nested-Loops-and-Patterns/LetterLikePattern.java` — CT java & if-else.zip
- `05-Nested-Loops-and-Patterns/DoubleLetterBHorizontal.java` — CT java & if-else.zip
- `08-Earlier-Attempts/StarGridPrintlnPractice.java.txt` — CT java & if-else.zip
- `05-Nested-Loops-and-Patterns/LetterHPattern.java` — CT java & if-else.zip
- `05-Nested-Loops-and-Patterns/SolidRectanglePattern.java` — CT java & if-else.zip
- `05-Nested-Loops-and-Patterns/LetterPatternCombination.java` — CT java & if-else.zip
- `05-Nested-Loops-and-Patterns/DoubleGeometricPatternHorizontal.java` — CT java & if-else.zip
- `06-Number-System/OctalToDecimal.java` — amittttttttt3.zip
- `06-Number-System/DecimalToBinary.java` — amittttttttt3.zip
- `06-Number-System/BinaryDigitCheck.java` — amittttttttt3.zip
- `07-Combined-Challenges/PrimePalindromePrimeDigitSumAlternative.java` — amittttttttt3.zip
- `07-Combined-Challenges/PrimePalindromePrimeDigitSum.java` — amittttttttt3.zip
- `07-Combined-Challenges/HarshadPrimePalindrome.java` — amittttttttt3.zip
- `03-Divisors-and-Primes/PrimeNumbers.java` — amittttttttt3.zip
- Duplicate `PalindromeCheck` from second archive omitted (same exercise).
- Duplicate `PalindromeNumbers` from second archive omitted (same exercise).
- `04-Special-Numbers/ArmstrongNumbers.java` — amittttttttt3.zip
- `04-Special-Numbers/DisariumNumbers.java` — amittttttttt3.zip
- `04-Special-Numbers/PerfectNumbers.java` — amittttttttt3.zip
- `04-Special-Numbers/SpyNumbers.java` — amittttttttt3.zip
- `04-Special-Numbers/AutomorphicNumbers.java` — amittttttttt3.zip
- `04-Special-Numbers/PrimeArmstrongNumbers.java` — amittttttttt3.zip
- `04-Special-Numbers/StrongNumbers.java` — amittttttttt3.zip
- `01-Loop-Basics/PrintOneToN.java` — new assisted practice exercise
- `01-Loop-Basics/CountdownWhile.java` — new assisted practice exercise
- `01-Loop-Basics/DoWhileExample.java` — new assisted practice exercise
- `01-Loop-Basics/SumNaturalNumbers.java` — new assisted practice exercise
- `01-Loop-Basics/MultiplicationTable.java` — new assisted practice exercise
- `01-Loop-Basics/Factorial.java` — new assisted practice exercise
- `01-Loop-Basics/BreakContinue.java` — new assisted practice exercise
- `01-Loop-Basics/FibonacciSeries.java` — new assisted practice exercise
- `02-Digit-Logic/SumOfDigits.java` — new assisted practice exercise
- `03-Divisors-and-Primes/PrimeCheck.java` — new assisted practice exercise
- `05-Nested-Loops-and-Patterns/IncreasingStarTriangle.java` — new assisted practice exercise
- `05-Nested-Loops-and-Patterns/NumberTriangle.java` — new assisted practice exercise
- `05-Nested-Loops-and-Patterns/RightAlignedTriangle.java` — new assisted practice exercise
