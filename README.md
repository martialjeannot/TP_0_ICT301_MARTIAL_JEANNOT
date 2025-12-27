NOM : MARTIAL JEANNOT MAA 
MATRICULE : 23U2355
ICT 301


faisons une brieve explication des differentes principes SOLID:

S – SRP : Single Responsibility Principle

Une classe ne doit avoir qu’une seule responsabilité.
Exemple : ne pas mélanger gestion des utilisateurs et envoi d’email dans la même classe.

O – OCP : Open/Closed Principle

Une classe doit être ouverte à l’extension mais fermée à la modification.
Exemple : ajouter une nouvelle opération sans modifier le code existant.

L – LSP : Liskov Substitution Principle

Une sous-classe doit pouvoir remplacer sa classe mère sans casser le programme.
Exemple : une autruche ne doit pas hériter d’une classe Oiseau qui oblige à voler.

I – ISP : Interface Segregation Principle

Les interfaces doivent être spécifiques et légères, pas trop générales.
Exemple : un robot ne devrait pas implémenter une méthode manger() inutile.

D – DIP : Dependency Inversion Principle

Les modules de haut niveau doivent dépendre d’abstractions, pas de classes concrètes.
Exemple : un processeur de commandes dépend d’une interface Database, pas directement de MySQLDatabase.