
<div align=center>

# Coffee Machine Simulator (Java)

</div>

<p align=center>
<img src="./coffee_machine_with_java.png" style="align: center; width: 300px">
</p>

#

<details>
<summary>German</summary>

###

Wie der Titel schon sagt, handelt es sich hier um einen Kaffeemaschinen Simulator. Als ***Design*** wurde das ***Command Pattern*** genutzt, welches sich hier am besten für geeignet hat, da die Maschine verschiedene Aktionen ausführen muss, wie z.B.: <code>buy</code>, <code>fill</code>, <code>take</code>, <code>clean</code>, <code>remaining</code> und <code>exit</code>, wobei letzteres in diesem Fall einfach nur die Schleife unterbricht und somit keine eigene *Command Klasse* benötigte.

<div align=center>

## Zu der App
</div>

- Die App ist eine reine Konsolen App
- Man darf die gewünschte Aktion wählen, erlaubt sind:
  - <code>buy</code>
  - <code>fill</code>
  - <code>take</code>
  - <code>clean</code>
  - <code>remaining</code>
  - <code>exit</code>
- beim auswählen von <code>buy</code> wird man gefragt ob man ***espresso, latte oder cappuccino*** trinken möchte, jedes Getränk verbraucht unterschiedlich viel ***Wasser, Milch und Kaffee Bohnen***, jedoch jedes einzelne Getränk eine ***Kaffeetasse***.
Es wird überprüft ob genügend Zutaten sind, falls nicht wird man darauf hingewiesen und kann dann die Zutaten nachfüllen.
- mit <code>fill</code> kann man die Zutaten nachfüllen
- <code>take</code> erlaubt es einem das Geld von der Maschine abzuholen
- <code>clean</code> wird *nach jeder 10. Tasse nötig*, ohne das vorher die Maschine geputzt worden ist, wird diese keinen weiteren Kaffee brühen.
- <code>remaining</code> zeigt den aktuellen status der Maschine an, ***Wasserfüllmenge, Milchmenge im Tank, Kaffee Bohnen im Behälter, Kaffeetassen vorrätig, wie viel Geld die Maschine eingesammelt hat***
- <code>exit</code> unterbricht die Schleife und beendet somit das Programm

<div align=center>

## Wie kann ich diese testen?
</div>

- `git clone git@github.com:Dima0687/coffee-machine-simulator-with-java.git` 
- mit einer IDE öffnen, z.B. mit IntelliJ Community Edition
- Unter `src/main/java/de/eisner` auf `CoffeeMachine` gehen und `run` drücken!

<div align=center>

## Fazit

</div>

Auch wenn dieses Projekt als ***easy*** deklariert worden ist, war es schon anspruchsvoll, vor allem wenn man versucht hat es möglichst professionell hinzubekommen. Dieser Ehrgeiz, es so zu fertigen, wie es später auf der Arbeit höchstwahrscheinlich auch sein wird, ist der, der mich quasi bei jeder Aufgabe begleitet. ***Design Pattern*** sind bezogen auf **jede Programmiersprache** eigentlich, mit das wichtigste, was man lernen muss, um selbstständig, ordentliche und wartbare Software zu schreiben. Leider sind diese wie ich finde auch mit die Schwierigsten zu behalten. Wenn man Sie vor Augen hat, erscheinen Sie einem logisch, einfach nachvollziehbar, aber Sie fallen einem nicht auf Anhieb ein, noch jedenfalls nicht. Ich bin zuversichtlich, dass es auch mir bald gelingen wird, diese aus dem **Effeff** abzurufen und anzuwenden.

</br>
</br>
</details>
<details open>
<summary>English</summary>

###

As the title suggests, this is a coffee machine simulator. The ***command pattern*** was used as the ***design***, which was best suited here because the machine has to perform various actions, such as: <code>buy</code>, <code>fill</code>, <code>take</code>, <code>clean</code>, <code>remaining</code>, and <code>exit</code>, whereby the latter simply interrupts the loop in this case and therefore did not require its own *Command class*.

<div align=center>

## About the app
</div>

- The app is a console app only
- You can choose the desired action. The following are allowed:
  - <code>buy</code>
  - <code>fill</code>
  - <code>take</code>
  - <code>clean</code>
  - <code>remaining</code>
  - <code>exit</code>
- When you select <code>buy</code>, you will be asked whether you would like to buy ***espresso, latte, or cappuccino***. Each drink uses a different amount of ***water, milk, and coffee beans***, but each drink uses one ***coffee cup***.
The app checks whether there are enough ingredients. If not, you will be notified and can then refill the ingredients.
- With <code>fill</code> you can refill the ingredients.
- <code>take</code> allows you to collect the money from the machine.
- <code>clean</code> is *necessary after every 10 cups*. If the machine has not been cleaned beforehand, it will not brew any more coffee.
- <code>remaining</code> shows the current status of the machine, ***water level, amount of milk in the tank, coffee beans in the container, coffee cups in stock, how much money the machine has collected***
- <code>exit</code> interrupts the loop and thus ends the program

<div align=center>

## How can I test it?
</div>

- `git clone git@github.com:Dima0687/coffee-machine-simulator-with-java.git`
- Open with an IDE, e.g., IntelliJ Community Edition
- Go to `CoffeeMachine` under `src/main/java/de/eisner` and press `run`!

<div align=center>

## Conclusion

</div>

Even though this project was declared ***easy***, it was still challenging, especially when trying to do it as professionally as possible. This ambition to do it the way it will most likely be done later at work is what drives me in almost every task. ***Design patterns*** are actually one of the most important things you need to learn in **any programming language** in order to write independent, neat, and maintainable software. Unfortunately, I find them to be among the most difficult to remember. When you have them in front of you, they seem logical and easy to understand, but they don't come to mind right away, at least not yet. I am confident that I will soon be able to recall and apply them **instantly**.
</details>