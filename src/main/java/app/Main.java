package app;

import analyzer.PasswordAnalyzer;

import analyzer.SecurityReport;

import analyzer.StrengthCalculator;

import model.Password;

import rules.CommonPasswordRule;

import rules.DigitRule;

import rules.LengthRule;

import rules.LowerCaseRule;

import rules.PasswordRule;

import rules.RepetitionRule;

import rules.SpecialCharacterRule;

import rules.UppercaseRule;

import java.util.List;

import java.util.Scanner;

public class Main {

public static void main(String[] args){

    List<PasswordRule> rules = List.of(
            new LengthRule(),
            new UppercaseRule(),
            new LowerCaseRule(),
            new DigitRule(),
            new SpecialCharacterRule(),
            new RepetitionRule(),
            new CommonPasswordRule()
    );


    PasswordAnalyzer analyzer = new PasswordAnalyzer(rules, new StrengthCalculator());

    try (Scanner scanner = new Scanner(System.in)) {
        while (true) {
            System.out.print("Enter a password to analyze (or 'exit' or 'quit' to quit): ");
            if (!scanner.hasNextLine()) {
                break;
            }

            String input = scanner.nextLine();
            if (("exit".equalsIgnoreCase(input.trim()) || "quit".equalsIgnoreCase(input.trim()))) {
                break;
            }

            SecurityReport report = analyzer.analyze(new Password(input));
            System.out.println();
            System.out.println(report.formatReport());
            System.out.println();
        }
    }
}
}