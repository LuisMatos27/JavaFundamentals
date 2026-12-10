/* Understanding errors

Theres 3 types of erros: Sintax errors ; Semantics errors ; Error in real time execution

Real time erros the program executes but it find an error when executing the program .

Semantic errors happens when you write the words well but you miss the rules on how the languages organizes code for ex: 
var int = 0 makes no sense and the compilation will throw an error.

So Syntax error normally you forgot to insert something or mistyped ,
Semantic errors you cheated on the rules or you confuse the order although the words are corret,
Run time errors are errors where the program execute but in reading or executing the lines he finds a problem like division by zero 

 */

class UnderstandingSintaxErros{
	public static void main(String[] args){

		// Heres an example of a 2 sintax error- A " and a ; is missing
		/*
		UnderstandingErros.java:11: error: unclosed string literal
                System.out.println("Hello Java World!)
                                   ^
1 error

UnderstandingErros.java:18: error: ';' expected
                System.out.println("Hello Java World!")
                                                       ^
1 error

		*/
		System.out.println("This was a class about sintax,semantic and runTime errors in java !!! ");

		
		
	}
}