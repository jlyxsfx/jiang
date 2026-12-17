a)

brand: 

Modifikator: kein Modifikator 

Begründung: Das Feld ist im eigenen Paket sichtbar. Car und Vehicle liegen beide im Paket vehicles.


speed: 

Modifikator: protected 

Begründung: Das Feld ist in allen abgeleiteten Klassen sowie im eigenen Paket sichtbar. Car erbt von Vehicle.


b)

Prinzip: Ein Objekt einer abgeleiteten Klasse kann immer einer Variable vom Typ seiner Oberklasse zugeordnet werden. Vehicle ist die Oberklasse von Car.

getInfo() von Car: Bei überlagerten Methoden entscheidet sich im Allgemeinen erst zur Laufzeit, welche Methode zu verwenden ist. Car überlagert getInfo() von Vehicle.