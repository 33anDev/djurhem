# Djurhem

Ett Java program om ett djurhem med hundar, katter och Lejon.

## Hur man kör programmet
Öppna projektet i IntelliJ och kör Main.java med den gröna pilen (ser ut som en play knapp).

Utskrift från en körning:
```
Rhino (12.5 kg) säger woof woof
Lola (4.2 kg) säger Mjauuu!
Simba (190.0 kg) säger ROAR!
Fel: -3.0 kg går inte, vikten stoppades. Vikten är fortfarande 12.5 kg.
Antal djur på djurhemmet: 3
```

## Felsökning

Jag var osäker på om Katt skulle ligga i samma fil som Hund. Jag fick lära mig att varje klass måste ha en egen fil, så jag skapade Katt.java separat.

När jag lade till Lejon skapade jag Simba två gånger i Main av misstag. Då fick jag felet att variabeln redan fanns. När jag tog bort den ena raden råkade jag ta bort fel rad, så Simba skapades men skrevs aldrig ut. Jag löste det genom att ha kvar raden som skapar Simba högst upp och lägga till visaDjur(simba) efter loopen.



## Hjälpmedel

Jag använde AI (Claude) för att få en grundstruktur och förklaringar av koden, och studieguiden för att förstå arv och abstrakta klasser. Det som hjälpte mest var att köra programmet efter varje ändring och se hur utskriften ändrades.

Jag ändrade AI:ns förslag på flera sätt. Jag döpte djuren efter min gamla hund Rhino och min katt Lola, ändrade ljuden till egna, skrev om koden i min egen stil och gjorde MIN_VIKT private när jag såg att alla fält måste vara private. AI:n föreslog Kanin som tredje sort, men jag valde Lejon i stället.

## Ny sort (VG)
Jag lade till klassen Lejon och två rader i Main:
`Lejon simba = new Lejon("Simba", 190.0);` och `visaDjur(simba);`.
Inget annat behövde ändras eftersom visaDjur tar emot ett Djur, och Lejon är ett Djur. Lejon har sin egen ljud()-metod, så Java kör rätt version automatiskt.