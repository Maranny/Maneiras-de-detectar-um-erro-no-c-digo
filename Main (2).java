   System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite sua idade: ");
        if (scanner.hasNextInt()) {
            int idade = scanner.nextInt();

            if (idade > 0) {
                System.out.print("Digite sua nota final (0 a 10): ");
                if (scanner.hasNextDouble()) {
                    double nota = scanner.nextDouble();

                    if (nota >= 0 && nota <= 10) {
                        System.out.println("\n--- Dados do Aluno ---");
                        System.out.println("Nome: " + nome);
                        System.out.println("Idade: " + idade);
                        System.out.println("Nota: " + nota);
                    } else {
                        System.out.println("Erro: A nota deve estar entre 0 e 10.");
                    }
                } else {
                    System.out.println("Erro: Nota inválida.");
                }
            } else {
                System.out.println("Erro: Idade deve ser maior que 0.");
            }
        } else {
            System.out.println("Erro: Idade inválida.");
        }

        scanner.close();
    }
}