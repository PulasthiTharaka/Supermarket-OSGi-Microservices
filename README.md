# Supermarket OSGi Microservices

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![OSGi](https://img.shields.io/badge/OSGi-EF7B00?style=flat)
![Eclipse](https://img.shields.io/badge/Eclipse-2C2255?style=flat&logo=eclipseide&logoColor=white)
![Built in](https://img.shields.io/badge/built%20in-2022-lightgrey?style=flat)

A console supermarket system split into independent OSGi services. Each section of the shop has a **producer** bundle that publishes a service and a **consumer** bundle that finds and uses it.

![Bakery order in the console](docs/bakery-order.png)

## Features

| Section | What it does |
|---|---|
| Grocery | Staff sign-in, five categories, ordering and billing |
| Bakery | Menu, multi-item orders and a bill |
| Meats and seafoods | Chicken, pork, mutton, fish and beef, with ordering and billing |
| Pharmacy | Tablets, syrups, first aid, personal care and health devices, with ordering and billing |

Producers and consumers can be installed, started and stopped separately.

## Tech stack

Java 15 · OSGi · Eclipse Plug-in Development Environment (Equinox)

## Structure

```text
GroceryPublisher/            GrocerySubscriber/
BakeryPublisher/             BakerySubscriber/
MeatsAndSeafoodsPublisher/   MeatsAndSeafoodsSubscriber/
PharmacyPublisher/           PharmacySubscriber/
```

A producer registers its interface (for example `BakeryPublish`) in its `BundleActivator`. The consumer imports that package and looks the service up in the OSGi registry.

## Run it

1. Install the **Eclipse IDE for RCP and RAP Developers** and JDK 15 or later.
2. Choose **File > Import > Existing Projects into Workspace** and select this folder.
3. Open **Run > Run Configurations > OSGi Framework** and create a configuration.
4. Tick one producer and its matching consumer, then click **Add Required Bundles**.
5. For Grocery, set your own sign-in under **Arguments > VM arguments**:

   ```text
   -Dgrocery.user=<user> -Dgrocery.password=<password>
   ```

6. Click **Run** and use the menu in the console.

Run one section at a time, because every consumer reads from the same console.

## Known limitations

- Items and prices are fixed in the code, and nothing is saved.
- The pharmacy "Add Items" option only echoes what you type, and "Remove Items" isn't implemented.
- The beef list still contains some chicken items.
- The Grocery sign-in is a simple demo check, not real security.

## Team

University group project, 2022:

- Perera P.L.D.N
- Fernando M.I.N
- Gunasekara P.T.E.W ([PulasthiTharaka](https://github.com/PulasthiTharaka))
- Munasinghe M.H.M
