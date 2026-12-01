# Value diversity per attribute

**Table values interpretation:**

- Values are compared only with values of the same attribute (Class.attribute). Each
attribute with at least two values gets a diversity score, and the scores are averaged
over the attributes, each with the same weight.
- **1.0** means that the values are completely **different**.
- **0.0** means the values are entirely **identical**.
- **NaN** indicates that no attribute of that type has at least two values.

Within: mean ± standard deviation of the per-instance scores over the instances that
have at least one attribute of that type with two or more values (n). Across: the
values of each attribute are pooled over the 30 instances of a domain and strategy.
The ALL rows average over all instances (within) and over the attributes of all
domains (across). Enumeration and Boolean attributes are measured with Shannon evenness.

## Summary

| Domain | Strategy | Scope | Numeric | StringEquals | StringLv |
|---|---|---|---|---|---|
| addressbook | IL | Within | -- | 0.9533 ± 0.0259 (n=30) | 0.6471 ± 0.0258 (n=30) |
| addressbook | IL | Across | -- | 0.9827 | 0.7028 |
| bank | IL | Within | 1.0000 ± 0.0000 (n=30) | 0.9703 ± 0.0348 (n=30) | 0.7266 ± 0.0621 (n=30) |
| bank | IL | Across | 0.9760 | 0.9976 | 0.7806 |
| football | IL | Within | 0.7590 ± 0.0434 (n=30) | 0.8458 ± 0.0629 (n=30) | 0.5065 ± 0.0198 (n=30) |
| football | IL | Across | 0.6849 | 0.9845 | 0.5899 |
| hotelmanagement | IL | Within | 0.8530 ± 0.1692 (n=27) | 0.9650 ± 0.1153 (n=25) | 0.4599 ± 0.2140 (n=25) |
| hotelmanagement | IL | Across | 0.8998 | 0.9997 | 0.6122 |
| myexpenses | IL | Within | 0.9834 ± 0.0645 (n=28) | 0.9881 ± 0.0185 (n=30) | 0.5613 ± 0.1105 (n=30) |
| myexpenses | IL | Across | 0.9954 | 0.9975 | 0.5825 |
| pickupnet | IL | Within | 1.0000 ± 0.0000 (n=30) | 1.0000 ± 0.0000 (n=30) | 0.5102 ± 0.0221 (n=30) |
| pickupnet | IL | Across | 1.0000 | 1.0000 | 0.6189 |
| restaurant | IL | Within | 0.9636 ± 0.0417 (n=30) | 0.9745 ± 0.0232 (n=30) | 0.5478 ± 0.0198 (n=30) |
| restaurant | IL | Across | 0.9449 | 0.9969 | 0.6303 |
| statemachine | IL | Within | 0.9169 ± 0.0561 (n=30) | 0.9988 ± 0.0029 (n=30) | 0.8308 ± 0.0183 (n=30) |
| statemachine | IL | Across | 0.9034 | 0.9992 | 0.8520 |
| vehiclerental | IL | Within | 0.9686 ± 0.0298 (n=30) | 0.9981 ± 0.0049 (n=30) | 0.4976 ± 0.0289 (n=30) |
| vehiclerental | IL | Across | 0.9400 | 0.9859 | 0.4913 |
| videoclub | IL | Within | 0.9589 ± 0.0327 (n=30) | 0.9607 ± 0.0307 (n=30) | 0.6363 ± 0.0609 (n=30) |
| videoclub | IL | Across | 0.9102 | 0.9990 | 0.7216 |
| ALL | IL | Within | 0.9342 ± 0.1003 (n=265) | 0.9655 ± 0.0616 (n=295) | 0.5946 ± 0.1358 (n=295) |
| ALL | IL | Across | 0.8936 | 0.9915 | 0.6240 |
| addressbook | CoT | Within | -- | 0.9604 ± 0.0490 (n=27) | 0.6833 ± 0.0949 (n=27) |
| addressbook | CoT | Across | -- | 0.9785 | 0.7082 |
| bank | CoT | Within | 0.9598 ± 0.0651 (n=30) | 0.9835 ± 0.0420 (n=30) | 0.7773 ± 0.0589 (n=30) |
| bank | CoT | Across | 0.9582 | 0.9950 | 0.8128 |
| football | CoT | Within | 0.8069 ± 0.1144 (n=30) | 0.9472 ± 0.0386 (n=30) | 0.5536 ± 0.0293 (n=30) |
| football | CoT | Across | 0.7795 | 0.9967 | 0.6227 |
| hotelmanagement | CoT | Within | 0.9054 ± 0.1402 (n=30) | 0.9361 ± 0.1237 (n=30) | 0.5681 ± 0.1657 (n=30) |
| hotelmanagement | CoT | Across | 0.9140 | 0.9935 | 0.6189 |
| myexpenses | CoT | Within | 0.9243 ± 0.2058 (n=27) | 0.9126 ± 0.1507 (n=29) | 0.6132 ± 0.1478 (n=29) |
| myexpenses | CoT | Across | 0.9744 | 0.9893 | 0.6447 |
| pickupnet | CoT | Within | 0.9883 ± 0.0386 (n=29) | 0.9774 ± 0.0878 (n=29) | 0.5241 ± 0.0560 (n=29) |
| pickupnet | CoT | Across | 0.9983 | 0.9996 | 0.7042 |
| restaurant | CoT | Within | 0.9089 ± 0.0690 (n=30) | 0.9479 ± 0.0515 (n=30) | 0.5958 ± 0.0409 (n=30) |
| restaurant | CoT | Across | 0.9487 | 0.9957 | 0.6863 |
| statemachine | CoT | Within | 0.9065 ± 0.1995 (n=25) | 1.0000 ± 0.0000 (n=30) | 0.8325 ± 0.0497 (n=30) |
| statemachine | CoT | Across | 0.9281 | 0.9999 | 0.8650 |
| vehiclerental | CoT | Within | 0.9479 ± 0.1332 (n=30) | 0.9797 ± 0.0470 (n=30) | 0.5886 ± 0.0853 (n=30) |
| vehiclerental | CoT | Across | 0.9518 | 0.9934 | 0.5783 |
| videoclub | CoT | Within | 0.8632 ± 0.2239 (n=29) | 0.9768 ± 0.0429 (n=29) | 0.6962 ± 0.1135 (n=29) |
| videoclub | CoT | Across | 0.8886 | 0.9980 | 0.7396 |
| ALL | CoT | Within | 0.9122 ± 0.1532 (n=260) | 0.9623 ± 0.0801 (n=294) | 0.6432 ± 0.1353 (n=294) |
| ALL | CoT | Across | 0.9134 | 0.9931 | 0.6660 |

## Attributes

Per attribute: number of values and distinct values pooled over the 30 instances, the
across-instance score, and the mean within-instance score over the instances in which
the attribute has at least two values (n).

### addressbook

| Attribute | Strategy | Values | Distinct | Numeric across | StringEquals across | StringLv across | Numeric within | StringEquals within | StringLv within |
|---|---|---|---|---|---|---|---|---|---|
| Contact.name | IL | 201 | 201 | -- | 1.0000 | 0.8334 | -- | 1.0000 ± 0.0000 (n=30) | 0.8207 ± 0.0369 (n=30) |
| Contact.phone | IL | 201 | 201 | -- | 1.0000 | 0.3790 | -- | 1.0000 ± 0.0000 (n=30) | 0.2037 ± 0.0552 (n=30) |
| Contact.website | IL | 201 | 117 | -- | 0.8224 | 0.6189 | -- | 0.8418 ± 0.1086 (n=30) | 0.6313 ± 0.0898 (n=30) |
| Contact.email | IL | 201 | 201 | -- | 1.0000 | 0.6522 | -- | 1.0000 ± 0.0000 (n=30) | 0.4986 ± 0.0825 (n=30) |
| Note.author | IL | 126 | 117 | -- | 0.9987 | 0.8367 | -- | 0.9711 ± 0.0778 (n=30) | 0.8167 ± 0.0876 (n=30) |
| Note.time | IL | 126 | 124 | -- | 0.9997 | 0.2544 | -- | 1.0000 ± 0.0000 (n=30) | 0.2706 ± 0.0253 (n=30) |
| Note.comment | IL | 126 | 126 | -- | 1.0000 | 0.7574 | -- | 1.0000 ± 0.0000 (n=30) | 0.7693 ± 0.0136 (n=30) |
| Company.industry | IL | 91 | 80 | -- | 0.9973 | 0.8329 | -- | 0.9583 ± 0.0958 (n=28) | 0.7685 ± 0.1199 (n=28) |
| Person.title | IL | 110 | 105 | -- | 0.9990 | 0.8158 | -- | 0.9976 ± 0.0124 (n=28) | 0.8055 ± 0.0965 (n=28) |
| Address.city | IL | 166 | 72 | -- | 0.9812 | 0.8473 | -- | 0.7099 ± 0.2319 (n=30) | 0.6061 ± 0.2111 (n=30) |
| Address.houseNr | IL | 166 | 130 | -- | 0.9962 | 0.7871 | -- | 1.0000 ± 0.0000 (n=30) | 0.8268 ± 0.0726 (n=30) |
| Address.street | IL | 166 | 148 | -- | 0.9984 | 0.8189 | -- | 0.9622 ± 0.0953 (n=30) | 0.7655 ± 0.0940 (n=30) |
| Contact.name | CoT | 178 | 171 | -- | 0.9994 | 0.8509 | -- | 0.9962 ± 0.0192 (n=26) | 0.8440 ± 0.0546 (n=26) |
| Contact.phone | CoT | 178 | 174 | -- | 0.9997 | 0.6463 | -- | 0.9962 ± 0.0192 (n=26) | 0.5557 ± 0.1204 (n=26) |
| Contact.website | CoT | 178 | 169 | -- | 0.9977 | 0.5295 | -- | 0.9885 ± 0.0423 (n=26) | 0.5304 ± 0.1895 (n=26) |
| Contact.email | CoT | 178 | 168 | -- | 0.9989 | 0.6658 | -- | 0.9936 ± 0.0227 (n=26) | 0.6601 ± 0.1168 (n=26) |
| Note.author | CoT | 194 | 146 | -- | 0.9966 | 0.8600 | -- | 0.8520 ± 0.2209 (n=23) | 0.7296 ± 0.2072 (n=23) |
| Note.time | CoT | 194 | 86 | -- | 0.9885 | 0.3006 | -- | 0.9717 ± 0.0555 (n=23) | 0.2548 ± 0.1678 (n=23) |
| Note.comment | CoT | 194 | 191 | -- | 0.9998 | 0.7754 | -- | 0.9928 ± 0.0340 (n=23) | 0.7666 ± 0.0363 (n=23) |
| Company.industry | CoT | 88 | 88 | -- | 1.0000 | 0.8038 | -- | 1.0000 ± 0.0000 (n=22) | 0.7388 ± 0.1387 (n=22) |
| Person.title | CoT | 90 | 12 | -- | 0.7778 | 0.4495 | -- | 0.8605 ± 0.1480 (n=23) | 0.4671 ± 0.1997 (n=23) |
| Address.city | CoT | 197 | 121 | -- | 0.9932 | 0.8804 | -- | 0.8435 ± 0.2516 (n=23) | 0.7460 ± 0.2343 (n=23) |
| Address.houseNr | CoT | 197 | 120 | -- | 0.9922 | 0.8827 | -- | 0.9863 ± 0.0611 (n=23) | 0.9073 ± 0.0695 (n=23) |
| Address.street | CoT | 197 | 175 | -- | 0.9987 | 0.8540 | -- | 0.9839 ± 0.0613 (n=23) | 0.8268 ± 0.0644 (n=23) |

### bank

| Attribute | Strategy | Values | Distinct | Numeric across | StringEquals across | StringLv across | Numeric within | StringEquals within | StringLv within |
|---|---|---|---|---|---|---|---|---|---|
| Account.balance | IL | 141 | 91 | 0.9723 | -- | -- | 1.0000 ± 0.0000 (n=30) | -- | -- |
| Person.age | IL | 190 | 58 | 0.9796 | -- | -- | 1.0000 ± 0.0000 (n=30) | -- | -- |
| Bank.country | IL | 63 | 47 | -- | 0.9913 | 0.8506 | -- | 0.9359 ± 0.2071 (n=26) | 0.7964 ± 0.2151 (n=26) |
| Bank.name | IL | 63 | 63 | -- | 1.0000 | 0.7341 | -- | 1.0000 ± 0.0000 (n=26) | 0.7448 ± 0.1038 (n=26) |
| Bank.bic | IL | 63 | 63 | -- | 1.0000 | 0.6882 | -- | 1.0000 ± 0.0000 (n=26) | 0.6662 ± 0.0863 (n=26) |
| Account.iban | IL | 141 | 141 | -- | 1.0000 | 0.6640 | -- | 1.0000 ± 0.0000 (n=30) | 0.5008 ± 0.2025 (n=30) |
| Person.firstName | IL | 190 | 172 | -- | 0.9990 | 0.8690 | -- | 1.0000 ± 0.0000 (n=30) | 0.8849 ± 0.0362 (n=30) |
| Person.lastName | IL | 190 | 127 | -- | 0.9955 | 0.8778 | -- | 0.8996 ± 0.0565 (n=30) | 0.7997 ± 0.0744 (n=30) |
| Account.balance | CoT | 143 | 90 | 0.9456 | -- | -- | 0.9250 ± 0.1247 (n=29) | -- | -- |
| Person.age | CoT | 212 | 59 | 0.9708 | -- | -- | 0.9922 ± 0.0172 (n=30) | -- | -- |
| Bank.country | CoT | 79 | 40 | -- | 0.9802 | 0.8233 | -- | 0.9872 ± 0.0641 (n=26) | 0.8264 ± 0.1032 (n=26) |
| Bank.name | CoT | 79 | 78 | -- | 0.9997 | 0.7811 | -- | 1.0000 ± 0.0000 (n=26) | 0.7832 ± 0.0752 (n=26) |
| Bank.bic | CoT | 79 | 78 | -- | 0.9997 | 0.7687 | -- | 1.0000 ± 0.0000 (n=26) | 0.7527 ± 0.1458 (n=26) |
| Account.iban | CoT | 143 | 138 | -- | 0.9994 | 0.7484 | -- | 1.0000 ± 0.0000 (n=29) | 0.5682 ± 0.1600 (n=29) |
| Person.firstName | CoT | 212 | 162 | -- | 0.9965 | 0.8750 | -- | 1.0000 ± 0.0000 (n=30) | 0.8975 ± 0.0370 (n=30) |
| Person.lastName | CoT | 212 | 138 | -- | 0.9948 | 0.8805 | -- | 0.9433 ± 0.1250 (n=30) | 0.8464 ± 0.1057 (n=30) |

### football

| Attribute | Strategy | Values | Distinct | Numeric across | StringEquals across | StringLv across | Numeric within | StringEquals within | StringLv within |
|---|---|---|---|---|---|---|---|---|---|
| MatchEvent.time | IL | 283 | 83 | 0.9868 | -- | -- | 1.0000 ± 0.0000 (n=30) | -- | -- |
| Player.age | IL | 302 | 24 | 0.9364 | -- | -- | 0.9787 ± 0.0386 (n=30) | -- | -- |
| MatchReport.duration | IL | 56 | 2 | 0.0357 | -- | -- | 0.0000 ± 0.0000 (n=25) | -- | -- |
| MatchReport.scoreVisitor | IL | 56 | 4 | 0.7110 | -- | -- | 0.9600 ± 0.1960 (n=25) | -- | -- |
| MatchReport.scoreLocal | IL | 56 | 5 | 0.7597 | -- | -- | 1.0000 ± 0.0000 (n=25) | -- | -- |
| MatchPlayer.goals | IL | 249 | 4 | 0.5464 | -- | -- | 0.5107 ± 0.2220 (n=30) | -- | -- |
| MatchPlayer.rating | IL | 249 | 5 | 0.6757 | -- | -- | 0.6879 ± 0.1487 (n=30) | -- | -- |
| MatchPlayerPosition.number | IL | 249 | 11 | 0.8277 | -- | -- | 0.8995 ± 0.0559 (n=30) | -- | -- |
| Club.name | IL | 87 | 86 | -- | 0.9997 | 0.7986 | -- | 1.0000 ± 0.0000 (n=30) | 0.8436 ± 0.0918 (n=30) |
| Club.homeGround | IL | 87 | 87 | -- | 1.0000 | 0.7898 | -- | 1.0000 ± 0.0000 (n=30) | 0.8416 ± 0.0537 (n=30) |
| Club.chairman | IL | 87 | 87 | -- | 1.0000 | 0.8305 | -- | 1.0000 ± 0.0000 (n=30) | 0.8498 ± 0.0582 (n=30) |
| Team.name | IL | 107 | 107 | -- | 1.0000 | 0.7216 | -- | 1.0000 ± 0.0000 (n=30) | 0.5948 ± 0.1268 (n=30) |
| Competition.name | IL | 40 | 40 | -- | 1.0000 | 0.7967 | -- | 1.0000 ± 0.0000 (n=10) | 0.8316 ± 0.0764 (n=10) |
| Competition.type | IL | 40 | 10 | -- | 0.8128 | 0.7201 | -- | 1.0000 ± 0.0000 (n=10) | 0.9000 ± 0.0677 (n=10) |
| TrainingSession.date | IL | 129 | 85 | -- | 0.9947 | 0.3035 | -- | 0.7200 ± 0.2519 (n=30) | 0.0793 ± 0.0373 (n=30) |
| TrainingSession.location | IL | 129 | 127 | -- | 0.9998 | 0.6907 | -- | 0.9889 ± 0.0598 (n=30) | 0.6374 ± 0.0809 (n=30) |
| TrainingSession.purpose | IL | 129 | 101 | -- | 0.9941 | 0.7163 | -- | 1.0000 ± 0.0000 (n=30) | 0.7565 ± 0.0307 (n=30) |
| TrainingNotes.note | IL | 137 | 136 | -- | 0.9999 | 0.7568 | -- | 1.0000 ± 0.0000 (n=30) | 0.7753 ± 0.0156 (n=30) |
| TrainingNotes.date | IL | 137 | 85 | -- | 0.9939 | 0.3043 | -- | 0.7100 ± 0.2505 (n=30) | 0.0783 ± 0.0374 (n=30) |
| Match.date | IL | 56 | 56 | -- | 1.0000 | 0.3106 | -- | 1.0000 ± 0.0000 (n=25) | 0.1040 ± 0.0196 (n=25) |
| TrainingFailedToAttend.reason | IL | 59 | 24 | -- | 0.9456 | 0.7857 | -- | 1.0000 ± 0.0000 (n=21) | 0.8750 ± 0.1057 (n=21) |
| Player.name | IL | 302 | 296 | -- | 0.9999 | 0.8372 | -- | 1.0000 ± 0.0000 (n=30) | 0.8510 ± 0.0203 (n=30) |
| Player.phoneNumber | IL | 302 | 302 | -- | 1.0000 | 0.2404 | -- | 1.0000 ± 0.0000 (n=30) | 0.1082 ± 0.0146 (n=30) |
| MatchNote.note | IL | 57 | 57 | -- | 1.0000 | 0.7432 | -- | 1.0000 ± 0.0000 (n=25) | 0.7776 ± 0.0393 (n=25) |
| MatchNote.date | IL | 57 | 56 | -- | 0.9994 | 0.3103 | -- | 0.9867 ± 0.0653 (n=25) | 0.1027 ± 0.0209 (n=25) |
| TrainingObjective.areaToImprove | IL | 311 | 160 | -- | 0.9904 | 0.7608 | -- | 1.0000 ± 0.0000 (n=30) | 0.7815 ± 0.0183 (n=30) |
| TrainingObjective.startDate | IL | 311 | 39 | -- | 0.9709 | 0.2551 | -- | 0.1121 ± 0.2551 (n=30) | 0.0112 ± 0.0255 (n=30) |
| TrainingObjective.endDate | IL | 311 | 39 | -- | 0.9709 | 0.2725 | -- | 0.1121 ± 0.2551 (n=30) | 0.0112 ± 0.0255 (n=30) |
| PlayerNotes.note | IL | 62 | 61 | -- | 0.9995 | 0.7293 | -- | 1.0000 ± 0.0000 (n=27) | 0.7742 ± 0.0332 (n=27) |
| PlayerNotes.date | IL | 62 | 41 | -- | 0.9884 | 0.3049 | -- | 0.3580 ± 0.4438 (n=27) | 0.0531 ± 0.0733 (n=27) |
| MatchEvent.time | CoT | 317 | 92 | 0.9872 | -- | -- | 0.9617 ± 0.1886 (n=27) | -- | -- |
| Player.age | CoT | 339 | 27 | 0.9400 | -- | -- | 0.9756 ± 0.0391 (n=30) | -- | -- |
| MatchReport.duration | CoT | 52 | 15 | 0.7044 | -- | -- | 0.5889 ± 0.4825 (n=15) | -- | -- |
| MatchReport.scoreVisitor | CoT | 52 | 7 | 0.7421 | -- | -- | 0.9111 ± 0.2499 (n=15) | -- | -- |
| MatchReport.scoreLocal | CoT | 52 | 7 | 0.8047 | -- | -- | 1.0000 ± 0.0000 (n=15) | -- | -- |
| MatchPlayer.goals | CoT | 331 | 7 | 0.4371 | -- | -- | 0.4351 ± 0.2443 (n=30) | -- | -- |
| MatchPlayer.rating | CoT | 331 | 15 | 0.7318 | -- | -- | 0.7264 ± 0.2392 (n=30) | -- | -- |
| MatchPlayerPosition.number | CoT | 331 | 21 | 0.8887 | -- | -- | 0.9481 ± 0.0466 (n=30) | -- | -- |
| Club.name | CoT | 76 | 76 | -- | 1.0000 | 0.8199 | -- | 1.0000 ± 0.0000 (n=29) | 0.8208 ± 0.0714 (n=29) |
| Club.homeGround | CoT | 76 | 74 | -- | 0.9993 | 0.8163 | -- | 0.9655 ± 0.1825 (n=29) | 0.7891 ± 0.1785 (n=29) |
| Club.chairman | CoT | 76 | 72 | -- | 0.9986 | 0.8345 | -- | 1.0000 ± 0.0000 (n=29) | 0.8402 ± 0.0637 (n=29) |
| Team.name | CoT | 93 | 93 | -- | 1.0000 | 0.8086 | -- | 1.0000 ± 0.0000 (n=30) | 0.7483 ± 0.1379 (n=30) |
| Competition.name | CoT | 31 | 31 | -- | 1.0000 | 0.8036 | -- | 1.0000 ± 0.0000 (n=1) | 0.8182 ± 0.0000 (n=1) |
| Competition.type | CoT | 31 | 29 | -- | 0.9957 | 0.7750 | -- | 1.0000 ± 0.0000 (n=1) | 0.3667 ± 0.0000 (n=1) |
| TrainingSession.date | CoT | 123 | 94 | -- | 0.9952 | 0.3064 | -- | 0.8956 ± 0.2628 (n=30) | 0.1555 ± 0.0767 (n=30) |
| TrainingSession.location | CoT | 123 | 118 | -- | 0.9993 | 0.7924 | -- | 0.9829 ± 0.0619 (n=30) | 0.7039 ± 0.1183 (n=30) |
| TrainingSession.purpose | CoT | 123 | 122 | -- | 0.9999 | 0.7814 | -- | 1.0000 ± 0.0000 (n=30) | 0.7835 ± 0.0537 (n=30) |
| TrainingNotes.note | CoT | 191 | 191 | -- | 1.0000 | 0.7732 | -- | 1.0000 ± 0.0000 (n=30) | 0.7753 ± 0.0148 (n=30) |
| TrainingNotes.date | CoT | 191 | 89 | -- | 0.9893 | 0.2383 | -- | 0.7331 ± 0.2537 (n=30) | 0.1050 ± 0.0538 (n=30) |
| Match.date | CoT | 53 | 48 | -- | 0.9956 | 0.3179 | -- | 1.0000 ± 0.0000 (n=15) | 0.1475 ± 0.0719 (n=15) |
| TrainingFailedToAttend.reason | CoT | 95 | 92 | -- | 0.9993 | 0.7958 | -- | 1.0000 ± 0.0000 (n=20) | 0.8053 ± 0.0379 (n=20) |
| Player.name | CoT | 339 | 333 | -- | 0.9999 | 0.8407 | -- | 1.0000 ± 0.0000 (n=30) | 0.8340 ± 0.0302 (n=30) |
| Player.phoneNumber | CoT | 339 | 332 | -- | 0.9999 | 0.7387 | -- | 1.0000 ± 0.0000 (n=30) | 0.5849 ± 0.1050 (n=30) |
| MatchNote.note | CoT | 68 | 68 | -- | 1.0000 | 0.7554 | -- | 1.0000 ± 0.0000 (n=21) | 0.7616 ± 0.0302 (n=21) |
| MatchNote.date | CoT | 68 | 40 | -- | 0.9816 | 0.2390 | -- | 0.4746 ± 0.4330 (n=21) | 0.0665 ± 0.0699 (n=21) |
| TrainingObjective.areaToImprove | CoT | 369 | 325 | -- | 0.9991 | 0.7813 | -- | 1.0000 ± 0.0000 (n=30) | 0.7911 ± 0.0151 (n=30) |
| TrainingObjective.startDate | CoT | 369 | 124 | -- | 0.9880 | 0.2285 | -- | 0.8821 ± 0.1110 (n=30) | 0.1146 ± 0.0337 (n=30) |
| TrainingObjective.endDate | CoT | 369 | 138 | -- | 0.9915 | 0.2410 | -- | 0.9634 ± 0.0476 (n=30) | 0.1767 ± 0.0377 (n=30) |
| PlayerNotes.note | CoT | 111 | 111 | -- | 1.0000 | 0.7690 | -- | 1.0000 ± 0.0000 (n=30) | 0.7780 ± 0.0329 (n=30) |
| PlayerNotes.date | CoT | 111 | 85 | -- | 0.9952 | 0.2420 | -- | 0.9762 ± 0.0832 (n=30) | 0.1330 ± 0.0446 (n=30) |

### hotelmanagement

| Attribute | Strategy | Values | Distinct | Numeric across | StringEquals across | StringLv across | Numeric within | StringEquals within | StringLv within |
|---|---|---|---|---|---|---|---|---|---|
| Booking.bookingId | IL | 32 | 32 | 1.0000 | -- | -- | 1.0000 ± 0.0000 (n=1) | -- | -- |
| Bill.price | IL | 48 | 44 | 0.9911 | -- | -- | 1.0000 ± 0.0000 (n=16) | -- | -- |
| Bill.billId | IL | 48 | 48 | 1.0000 | -- | -- | 1.0000 ± 0.0000 (n=16) | -- | -- |
| FreeRoomTypesDTO.numBeds | IL | 48 | 5 | 0.6206 | -- | -- | 0.8431 ± 0.3257 (n=17) | -- | -- |
| FreeRoomTypesDTO.pricePerNight | IL | 48 | 40 | 0.9920 | -- | -- | 1.0000 ± 0.0000 (n=17) | -- | -- |
| FreeRoomTypesDTO.numFreeRooms | IL | 48 | 17 | 0.9158 | -- | -- | 1.0000 ± 0.0000 (n=17) | -- | -- |
| RoomExtra.price | IL | 43 | 27 | 0.9391 | -- | -- | 0.9487 ± 0.1009 (n=13) | -- | -- |
| Room.numBeds | IL | 64 | 3 | 0.5719 | -- | -- | 0.4889 ± 0.3611 (n=18) | -- | -- |
| Room.pricePerNight | IL | 64 | 30 | 0.9678 | -- | -- | 0.5130 ± 0.3767 (n=18) | -- | -- |
| Room.roomNumber | IL | 64 | 64 | 1.0000 | -- | -- | 1.0000 ± 0.0000 (n=18) | -- | -- |
| Booking.startDate | IL | 32 | 32 | -- | 1.0000 | 0.3923 | -- | 1.0000 ± 0.0000 (n=1) | 0.2667 ± 0.0000 (n=1) |
| Booking.endDate | IL | 32 | 32 | -- | 1.0000 | 0.3921 | -- | 1.0000 ± 0.0000 (n=1) | 0.3000 ± 0.0000 (n=1) |
| FreeRoomTypesDTO.roomTypeDescription | IL | 48 | 48 | -- | 1.0000 | 0.7465 | -- | 1.0000 ± 0.0000 (n=17) | 0.6536 ± 0.1527 (n=17) |
| Customer.firstName | IL | 32 | 32 | -- | 1.0000 | 0.8665 | -- | 1.0000 ± 0.0000 (n=1) | 0.8667 ± 0.0000 (n=1) |
| Customer.lastName | IL | 32 | 32 | -- | 1.0000 | 0.8902 | -- | 1.0000 ± 0.0000 (n=1) | 0.9444 ± 0.0000 (n=1) |
| RoomReservation.checkInDate | IL | 48 | 45 | -- | 0.9973 | 0.3947 | -- | 0.8542 ± 0.3327 (n=16) | 0.1031 ± 0.0487 (n=16) |
| RoomReservation.checkOutDate | IL | 48 | 48 | -- | 1.0000 | 0.3974 | -- | 1.0000 ± 0.0000 (n=16) | 0.1313 ± 0.0416 (n=16) |
| RoomExtra.description | IL | 43 | 43 | -- | 1.0000 | 0.8181 | -- | 1.0000 ± 0.0000 (n=13) | 0.8241 ± 0.0678 (n=13) |
| Booking.bookingId | CoT | 39 | 36 | 0.9960 | -- | -- | 1.0000 ± 0.0000 (n=8) | -- | -- |
| Bill.price | CoT | 69 | 50 | 0.9527 | -- | -- | 0.9015 ± 0.2861 (n=22) | -- | -- |
| Bill.billId | CoT | 69 | 66 | 0.9987 | -- | -- | 0.9545 ± 0.2083 (n=22) | -- | -- |
| FreeRoomTypesDTO.numBeds | CoT | 64 | 10 | 0.7490 | -- | -- | 0.8841 ± 0.2884 (n=23) | -- | -- |
| FreeRoomTypesDTO.pricePerNight | CoT | 64 | 44 | 0.9846 | -- | -- | 1.0000 ± 0.0000 (n=23) | -- | -- |
| FreeRoomTypesDTO.numFreeRooms | CoT | 64 | 15 | 0.8725 | -- | -- | 1.0000 ± 0.0000 (n=23) | -- | -- |
| RoomExtra.price | CoT | 107 | 56 | 0.9526 | -- | -- | 0.9526 ± 0.1956 (n=25) | -- | -- |
| Room.numBeds | CoT | 101 | 12 | 0.6764 | -- | -- | 0.8059 ± 0.2880 (n=24) | -- | -- |
| Room.pricePerNight | CoT | 101 | 55 | 0.9614 | -- | -- | 0.8245 ± 0.3275 (n=24) | -- | -- |
| Room.roomNumber | CoT | 101 | 82 | 0.9958 | -- | -- | 0.9583 ± 0.1998 (n=24) | -- | -- |
| Booking.startDate | CoT | 39 | 32 | -- | 0.9879 | 0.4106 | -- | 1.0000 ± 0.0000 (n=8) | 0.3875 ± 0.3059 (n=8) |
| Booking.endDate | CoT | 39 | 37 | -- | 0.9973 | 0.4083 | -- | 1.0000 ± 0.0000 (n=8) | 0.4125 ± 0.2891 (n=8) |
| FreeRoomTypesDTO.roomTypeDescription | CoT | 64 | 64 | -- | 1.0000 | 0.8092 | -- | 1.0000 ± 0.0000 (n=23) | 0.7877 ± 0.0919 (n=23) |
| Customer.firstName | CoT | 38 | 33 | -- | 0.9915 | 0.8912 | -- | 1.0000 ± 0.0000 (n=7) | 0.9635 ± 0.0694 (n=7) |
| Customer.lastName | CoT | 38 | 32 | -- | 0.9886 | 0.8985 | -- | 1.0000 ± 0.0000 (n=7) | 0.9367 ± 0.0778 (n=7) |
| RoomReservation.checkInDate | CoT | 69 | 53 | -- | 0.9898 | 0.3677 | -- | 0.7758 ± 0.3790 (n=22) | 0.1658 ± 0.1489 (n=22) |
| RoomReservation.checkOutDate | CoT | 69 | 56 | -- | 0.9932 | 0.3653 | -- | 0.8515 ± 0.3411 (n=22) | 0.1903 ± 0.1441 (n=22) |
| RoomExtra.description | CoT | 107 | 107 | -- | 1.0000 | 0.8002 | -- | 1.0000 ± 0.0000 (n=25) | 0.8065 ± 0.0339 (n=25) |

### myexpenses

| Attribute | Strategy | Values | Distinct | Numeric across | StringEquals across | StringLv across | Numeric within | StringEquals within | StringLv within |
|---|---|---|---|---|---|---|---|---|---|
| Expense.amount | IL | 50 | 49 | 0.9992 | -- | -- | 1.0000 ± 0.0000 (n=16) | -- | -- |
| Bill.amount | IL | 188 | 131 | 0.9915 | -- | -- | 0.9667 ± 0.1290 (n=28) | -- | -- |
| Expense.startDate | IL | 50 | 43 | -- | 0.9935 | 0.2536 | -- | 1.0000 ± 0.0000 (n=16) | 0.2208 ± 0.0978 (n=16) |
| Expense.endDate | IL | 50 | 45 | -- | 0.9959 | 0.2878 | -- | 1.0000 ± 0.0000 (n=16) | 0.2146 ± 0.0677 (n=16) |
| Bill.category | IL | 188 | 188 | -- | 1.0000 | 0.7735 | -- | 1.0000 ± 0.0000 (n=28) | 0.6567 ± 0.0991 (n=28) |
| Bill.date | IL | 188 | 135 | -- | 0.9959 | 0.2746 | -- | 0.9220 ± 0.1254 (n=28) | 0.1644 ± 0.0511 (n=28) |
| Comment.text | IL | 49 | 49 | -- | 1.0000 | 0.7623 | -- | 1.0000 ± 0.0000 (n=15) | 0.7683 ± 0.0247 (n=15) |
| Currency.name | IL | 54 | 52 | -- | 0.9986 | 0.7969 | -- | 1.0000 ± 0.0000 (n=22) | 0.8078 ± 0.1019 (n=22) |
| Currency.abbreviation | IL | 54 | 52 | -- | 0.9986 | 0.9285 | -- | 1.0000 ± 0.0000 (n=22) | 0.9798 ± 0.0721 (n=22) |
| Expense.amount | CoT | 62 | 50 | 0.9646 | -- | -- | 0.9333 ± 0.2494 (n=15) | -- | -- |
| Bill.amount | CoT | 191 | 138 | 0.9842 | -- | -- | 0.9115 ± 0.2136 (n=27) | -- | -- |
| Expense.startDate | CoT | 62 | 51 | -- | 0.9926 | 0.3925 | -- | 0.9333 ± 0.2494 (n=15) | 0.3678 ± 0.2139 (n=15) |
| Expense.endDate | CoT | 62 | 52 | -- | 0.9937 | 0.4040 | -- | 0.9111 ± 0.2572 (n=15) | 0.3671 ± 0.1937 (n=15) |
| Bill.category | CoT | 191 | 170 | -- | 0.9980 | 0.8214 | -- | 0.9568 ± 0.1903 (n=27) | 0.7766 ± 0.1616 (n=27) |
| Bill.date | CoT | 191 | 119 | -- | 0.9924 | 0.3559 | -- | 0.7825 ± 0.3226 (n=27) | 0.1779 ± 0.1414 (n=27) |
| Comment.text | CoT | 125 | 124 | -- | 0.9999 | 0.8153 | -- | 0.9938 ± 0.0315 (n=27) | 0.8205 ± 0.0624 (n=27) |
| Currency.name | CoT | 71 | 38 | -- | 0.9755 | 0.8106 | -- | 1.0000 ± 0.0000 (n=21) | 0.8231 ± 0.1062 (n=21) |
| Currency.abbreviation | CoT | 71 | 37 | -- | 0.9730 | 0.9132 | -- | 0.9524 ± 0.2130 (n=21) | 0.8963 ± 0.2243 (n=21) |

### pickupnet

| Attribute | Strategy | Values | Distinct | Numeric across | StringEquals across | StringLv across | Numeric within | StringEquals within | StringLv within |
|---|---|---|---|---|---|---|---|---|---|
| GeoLocation.latitude | IL | 172 | 172 | 1.0000 | -- | -- | 1.0000 ± 0.0000 (n=30) | -- | -- |
| GeoLocation.longitude | IL | 172 | 171 | 0.9999 | -- | -- | 1.0000 ± 0.0000 (n=30) | -- | -- |
| Driver.id | IL | 72 | 72 | -- | 1.0000 | 0.3771 | -- | 1.0000 ± 0.0000 (n=28) | 0.1736 ± 0.0352 (n=28) |
| Driver.name | IL | 72 | 72 | -- | 1.0000 | 0.8292 | -- | 1.0000 ± 0.0000 (n=28) | 0.8582 ± 0.0652 (n=28) |
| Shipment.id | IL | 119 | 119 | -- | 1.0000 | 0.3926 | -- | 1.0000 ± 0.0000 (n=30) | 0.1419 ± 0.0158 (n=30) |
| Address.text | IL | 172 | 172 | -- | 1.0000 | 0.6370 | -- | 1.0000 ± 0.0000 (n=30) | 0.5101 ± 0.0788 (n=30) |
| Customer.id | IL | 80 | 80 | -- | 1.0000 | 0.4304 | -- | 1.0000 ± 0.0000 (n=29) | 0.1833 ± 0.0226 (n=29) |
| Customer.name | IL | 80 | 80 | -- | 1.0000 | 0.8344 | -- | 1.0000 ± 0.0000 (n=29) | 0.8595 ± 0.0565 (n=29) |
| Customer.twitterUserName | IL | 80 | 80 | -- | 1.0000 | 0.8315 | -- | 1.0000 ± 0.0000 (n=29) | 0.8641 ± 0.0552 (n=29) |
| GeoLocation.latitude | CoT | 200 | 184 | 0.9980 | -- | -- | 0.9874 ± 0.0388 (n=29) | -- | -- |
| GeoLocation.longitude | CoT | 200 | 184 | 0.9985 | -- | -- | 0.9892 ± 0.0386 (n=29) | -- | -- |
| Driver.id | CoT | 80 | 79 | -- | 0.9997 | 0.5744 | -- | 0.9872 ± 0.0641 (n=26) | 0.2137 ± 0.1363 (n=26) |
| Driver.name | CoT | 80 | 78 | -- | 0.9994 | 0.8497 | -- | 0.9872 ± 0.0641 (n=26) | 0.8673 ± 0.0633 (n=26) |
| Shipment.id | CoT | 142 | 140 | -- | 0.9998 | 0.4980 | -- | 0.9762 ± 0.0858 (n=28) | 0.1360 ± 0.0668 (n=28) |
| Address.text | CoT | 200 | 198 | -- | 0.9999 | 0.8167 | -- | 1.0000 ± 0.0000 (n=29) | 0.6783 ± 0.1143 (n=29) |
| Customer.id | CoT | 81 | 80 | -- | 0.9997 | 0.5309 | -- | 0.9600 ± 0.1960 (n=25) | 0.1710 ± 0.1194 (n=25) |
| Customer.name | CoT | 81 | 79 | -- | 0.9994 | 0.8563 | -- | 0.9600 ± 0.1960 (n=25) | 0.8283 ± 0.1730 (n=25) |
| Customer.twitterUserName | CoT | 81 | 78 | -- | 0.9991 | 0.8031 | -- | 0.9600 ± 0.1960 (n=25) | 0.7777 ± 0.1763 (n=25) |

### restaurant

| Attribute | Strategy | Values | Distinct | Numeric across | StringEquals across | StringLv across | Numeric within | StringEquals within | StringLv within |
|---|---|---|---|---|---|---|---|---|---|
| Reservation.numberPeople | IL | 79 | 33 | 0.9455 | -- | -- | 1.0000 ± 0.0000 (n=29) | -- | -- |
| Reservation.number | IL | 79 | 79 | 1.0000 | -- | -- | 1.0000 ± 0.0000 (n=29) | -- | -- |
| Table.number | IL | 152 | 76 | 0.9881 | -- | -- | 1.0000 ± 0.0000 (n=30) | -- | -- |
| Table.capacity | IL | 152 | 12 | 0.8557 | -- | -- | 0.8221 ± 0.2006 (n=30) | -- | -- |
| MenuItem.prepTime | IL | 125 | 28 | 0.9435 | -- | -- | 1.0000 ± 0.0000 (n=30) | -- | -- |
| FoodItem.number | IL | 209 | 209 | 1.0000 | -- | -- | 1.0000 ± 0.0000 (n=30) | -- | -- |
| Owner.percentageShares | IL | 88 | 16 | 0.9065 | -- | -- | 0.8929 ± 0.2643 (n=28) | -- | -- |
| Cook.yearsOfExperience | IL | 86 | 17 | 0.9201 | -- | -- | 1.0000 ± 0.0000 (n=30) | -- | -- |
| Restaurant.name | IL | 39 | 39 | -- | 1.0000 | 0.8245 | -- | 1.0000 ± 0.0000 (n=9) | 0.8240 ± 0.0739 (n=9) |
| Reservation.time | IL | 79 | 59 | -- | 0.9890 | 0.4918 | -- | 1.0000 ± 0.0000 (n=29) | 0.5506 ± 0.1102 (n=29) |
| Reservation.date | IL | 79 | 57 | -- | 0.9922 | 0.3403 | -- | 0.7069 ± 0.2825 (n=29) | 0.0810 ± 0.0441 (n=29) |
| Reservation.name | IL | 79 | 79 | -- | 1.0000 | 0.8317 | -- | 1.0000 ± 0.0000 (n=29) | 0.8374 ± 0.0537 (n=29) |
| Reservation.phoneNumber | IL | 79 | 75 | -- | 0.9987 | 0.3856 | -- | 1.0000 ± 0.0000 (n=29) | 0.1530 ± 0.0418 (n=29) |
| Banquet.groupName | IL | 29 | 29 | -- | 1.0000 | 0.8001 | -- | -- | -- |
| Table.description | IL | 152 | 114 | -- | 0.9927 | 0.6889 | -- | 0.9953 ± 0.0151 (n=30) | 0.5565 ± 0.1342 (n=30) |
| ItemOrder.time | IL | 167 | 101 | -- | 0.9921 | 0.5206 | -- | 0.9892 ± 0.0355 (n=29) | 0.5067 ± 0.0528 (n=29) |
| MenuItem.description | IL | 125 | 123 | -- | 0.9997 | 0.8083 | -- | 1.0000 ± 0.0000 (n=30) | 0.8144 ± 0.0329 (n=30) |
| FoodItem.description | IL | 209 | 151 | -- | 0.9940 | 0.8332 | -- | 1.0000 ± 0.0000 (n=30) | 0.8397 ± 0.0272 (n=30) |
| Person.name | IL | 444 | 435 | -- | 0.9999 | 0.8250 | -- | 0.9997 ± 0.0017 (n=30) | 0.8368 ± 0.0106 (n=30) |
| Worker.dateOfBirth | IL | 316 | 314 | -- | 1.0000 | 0.4483 | -- | 1.0000 ± 0.0000 (n=30) | 0.4801 ± 0.0243 (n=30) |
| Worker.phoneNumber | IL | 316 | 264 | -- | 0.9989 | 0.3789 | -- | 1.0000 ± 0.0000 (n=30) | 0.2099 ± 0.0227 (n=30) |
| BusDriver.driverLicenseNr | IL | 35 | 35 | -- | 1.0000 | 0.6476 | -- | 1.0000 ± 0.0000 (n=12) | 0.7099 ± 0.0942 (n=12) |
| Reservation.numberPeople | CoT | 86 | 28 | 0.9248 | -- | -- | 0.9885 ± 0.0608 (n=29) | -- | -- |
| Reservation.number | CoT | 86 | 75 | 0.9962 | -- | -- | 1.0000 ± 0.0000 (n=29) | -- | -- |
| Table.number | CoT | 228 | 164 | 0.9965 | -- | -- | 1.0000 ± 0.0000 (n=29) | -- | -- |
| Table.capacity | CoT | 228 | 19 | 0.8327 | -- | -- | 0.7338 ± 0.2897 (n=29) | -- | -- |
| MenuItem.prepTime | CoT | 119 | 48 | 0.9788 | -- | -- | 1.0000 ± 0.0000 (n=28) | -- | -- |
| FoodItem.number | CoT | 168 | 120 | 0.9953 | -- | -- | 1.0000 ± 0.0000 (n=29) | -- | -- |
| Owner.percentageShares | CoT | 97 | 26 | 0.9414 | -- | -- | 0.8958 ± 0.2420 (n=28) | -- | -- |
| Cook.yearsOfExperience | CoT | 80 | 21 | 0.9244 | -- | -- | 0.6013 ± 0.3391 (n=25) | -- | -- |
| Restaurant.name | CoT | 45 | 45 | -- | 1.0000 | 0.8207 | -- | 1.0000 ± 0.0000 (n=13) | 0.8630 ± 0.0527 (n=13) |
| Reservation.time | CoT | 86 | 43 | -- | 0.9710 | 0.5138 | -- | 1.0000 ± 0.0000 (n=29) | 0.5674 ± 0.1274 (n=29) |
| Reservation.date | CoT | 86 | 58 | -- | 0.9899 | 0.2559 | -- | 0.5931 ± 0.4412 (n=29) | 0.0892 ± 0.0814 (n=29) |
| Reservation.name | CoT | 86 | 82 | -- | 0.9986 | 0.8466 | -- | 0.9655 ± 0.1015 (n=29) | 0.8177 ± 0.0976 (n=29) |
| Reservation.phoneNumber | CoT | 86 | 80 | -- | 0.9984 | 0.6860 | -- | 0.9310 ± 0.2030 (n=29) | 0.5369 ± 0.1964 (n=29) |
| Banquet.groupName | CoT | 35 | 35 | -- | 1.0000 | 0.8258 | -- | 1.0000 ± 0.0000 (n=6) | 0.8544 ± 0.0230 (n=6) |
| Table.description | CoT | 228 | 227 | -- | 1.0000 | 0.7691 | -- | 1.0000 ± 0.0000 (n=29) | 0.6003 ± 0.1724 (n=29) |
| ItemOrder.time | CoT | 194 | 104 | -- | 0.9869 | 0.5951 | -- | 0.9408 ± 0.1775 (n=29) | 0.4716 ± 0.1453 (n=29) |
| MenuItem.description | CoT | 119 | 118 | -- | 0.9999 | 0.8177 | -- | 1.0000 ± 0.0000 (n=28) | 0.8222 ± 0.0290 (n=28) |
| FoodItem.description | CoT | 168 | 142 | -- | 0.9969 | 0.8245 | -- | 1.0000 ± 0.0000 (n=29) | 0.8294 ± 0.0246 (n=29) |
| Person.name | CoT | 526 | 450 | -- | 0.9993 | 0.8331 | -- | 0.9936 ± 0.0077 (n=30) | 0.8388 ± 0.0111 (n=30) |
| Worker.dateOfBirth | CoT | 377 | 340 | -- | 0.9994 | 0.4567 | -- | 0.9875 ± 0.0157 (n=30) | 0.4841 ± 0.0314 (n=30) |
| Worker.phoneNumber | CoT | 377 | 351 | -- | 0.9995 | 0.6226 | -- | 0.9875 ± 0.0157 (n=30) | 0.3555 ± 0.1458 (n=30) |
| BusDriver.driverLicenseNr | CoT | 42 | 42 | -- | 1.0000 | 0.7412 | -- | 1.0000 ± 0.0000 (n=11) | 0.6271 ± 0.1696 (n=11) |

### statemachine

| Attribute | Strategy | Values | Distinct | Numeric across | StringEquals across | StringLv across | Numeric within | StringEquals within | StringLv within |
|---|---|---|---|---|---|---|---|---|---|
| TimeEvent.time | IL | 497 | 42 | 0.9034 | -- | -- | 0.9169 ± 0.0561 (n=30) | -- | -- |
| NamedElement.name | IL | 953 | 792 | -- | 0.9992 | 0.8520 | -- | 0.9988 ± 0.0029 (n=30) | 0.8308 ± 0.0183 (n=30) |
| TimeEvent.time | CoT | 248 | 48 | 0.9281 | -- | -- | 0.9065 ± 0.1995 (n=25) | -- | -- |
| NamedElement.name | CoT | 485 | 472 | -- | 0.9999 | 0.8650 | -- | 1.0000 ± 0.0000 (n=30) | 0.8325 ± 0.0497 (n=30) |

### vehiclerental

| Attribute | Strategy | Values | Distinct | Numeric across | StringEquals across | StringLv across | Numeric within | StringEquals within | StringLv within |
|---|---|---|---|---|---|---|---|---|---|
| RentalOffice.number | IL | 102 | 102 | 1.0000 | -- | -- | 1.0000 ± 0.0000 (n=30) | -- | -- |
| Vehicle.id | IL | 115 | 115 | 1.0000 | -- | -- | 1.0000 ± 0.0000 (n=30) | -- | -- |
| RentalAgreement.number | IL | 147 | 140 | 0.9993 | -- | -- | 1.0000 ± 0.0000 (n=30) | -- | -- |
| RentalAgreement.anticipatedDuration | IL | 147 | 23 | 0.9037 | -- | -- | 1.0000 ± 0.0000 (n=30) | -- | -- |
| RentalAgreement.depositPaid | IL | 147 | 22 | 0.8946 | -- | -- | 0.9706 ± 0.0403 (n=30) | -- | -- |
| RentalAgreement.quotedDailyRate | IL | 147 | 61 | 0.9763 | -- | -- | 0.9911 ± 0.0271 (n=30) | -- | -- |
| RentalAgreement.quotedRatePerMile | IL | 147 | 35 | 0.7134 | -- | -- | 0.7449 ± 0.2277 (n=30) | -- | -- |
| Truck.odometerReading | IL | 51 | 51 | 1.0000 | -- | -- | 1.0000 ± 0.0000 (n=22) | -- | -- |
| Truck.gasTankCapacity | IL | 51 | 23 | 0.9427 | -- | -- | 1.0000 ± 0.0000 (n=22) | -- | -- |
| Truck.mileage | IL | 51 | 10 | 0.8494 | -- | -- | 1.0000 ± 0.0000 (n=22) | -- | -- |
| Individual.driverLicenseNumber | IL | 48 | 48 | 1.0000 | -- | -- | 1.0000 ± 0.0000 (n=19) | -- | -- |
| Company.idNumber | IL | 37 | 37 | 1.0000 | -- | -- | 1.0000 ± 0.0000 (n=7) | -- | -- |
| RentalOffice.name | IL | 102 | 102 | -- | 1.0000 | 0.7500 | -- | 1.0000 ± 0.0000 (n=30) | 0.7531 ± 0.0611 (n=30) |
| RentalOffice.address | IL | 102 | 101 | -- | 0.9998 | 0.6973 | -- | 1.0000 ± 0.0000 (n=30) | 0.7166 ± 0.0307 (n=30) |
| Vehicle.licensePlateNumber | IL | 115 | 115 | -- | 1.0000 | 0.4843 | -- | 1.0000 ± 0.0000 (n=30) | 0.3685 ± 0.1060 (n=30) |
| Vehicle.registrationLastMaintenanceDate | IL | 115 | 99 | -- | 0.9971 | 0.2844 | -- | 1.0000 ± 0.0000 (n=30) | 0.3134 ± 0.0512 (n=30) |
| Vehicle.expirationDate | IL | 115 | 12 | -- | 0.8815 | 0.2331 | -- | 0.9822 ± 0.0469 (n=30) | 0.2507 ± 0.0656 (n=30) |
| RentalAgreement.rentalDate | IL | 147 | 94 | -- | 0.9889 | 0.2470 | -- | 1.0000 ± 0.0000 (n=30) | 0.1899 ± 0.0366 (n=30) |
| Customer.name | IL | 85 | 85 | -- | 1.0000 | 0.8280 | -- | 1.0000 ± 0.0000 (n=30) | 0.8313 ± 0.0354 (n=30) |
| Customer.address | IL | 85 | 85 | -- | 1.0000 | 0.7022 | -- | 1.0000 ± 0.0000 (n=30) | 0.7131 ± 0.0502 (n=30) |
| Individual.homePhone | IL | 48 | 48 | -- | 1.0000 | 0.3476 | -- | 1.0000 ± 0.0000 (n=19) | 0.3772 ± 0.0496 (n=19) |
| Individual.driverLicenseExpirationDate | IL | 48 | 40 | -- | 0.9920 | 0.3390 | -- | 1.0000 ± 0.0000 (n=19) | 0.3474 ± 0.0939 (n=19) |
| RentalOffice.number | CoT | 87 | 75 | 0.9965 | -- | -- | 1.0000 ± 0.0000 (n=26) | -- | -- |
| Vehicle.id | CoT | 121 | 109 | 0.9983 | -- | -- | 1.0000 ± 0.0000 (n=26) | -- | -- |
| RentalAgreement.number | CoT | 120 | 115 | 0.9993 | -- | -- | 1.0000 ± 0.0000 (n=21) | -- | -- |
| RentalAgreement.anticipatedDuration | CoT | 120 | 19 | 0.8730 | -- | -- | 0.9000 ± 0.2178 (n=21) | -- | -- |
| RentalAgreement.depositPaid | CoT | 120 | 34 | 0.9111 | -- | -- | 0.8418 ± 0.3088 (n=21) | -- | -- |
| RentalAgreement.quotedDailyRate | CoT | 120 | 61 | 0.9739 | -- | -- | 0.9053 ± 0.2256 (n=21) | -- | -- |
| RentalAgreement.quotedRatePerMile | CoT | 120 | 43 | 0.8359 | -- | -- | 0.8203 ± 0.2860 (n=21) | -- | -- |
| Truck.odometerReading | CoT | 60 | 52 | 0.9864 | -- | -- | 1.0000 ± 0.0000 (n=17) | -- | -- |
| Truck.gasTankCapacity | CoT | 60 | 37 | 0.9475 | -- | -- | 1.0000 ± 0.0000 (n=17) | -- | -- |
| Truck.mileage | CoT | 60 | 19 | 0.9096 | -- | -- | 0.9412 ± 0.2353 (n=17) | -- | -- |
| Individual.driverLicenseNumber | CoT | 48 | 44 | 0.9947 | -- | -- | 1.0000 ± 0.0000 (n=12) | -- | -- |
| Company.idNumber | CoT | 39 | 37 | 0.9960 | -- | -- | 1.0000 ± 0.0000 (n=11) | -- | -- |
| RentalOffice.name | CoT | 87 | 87 | -- | 1.0000 | 0.7943 | -- | 1.0000 ± 0.0000 (n=26) | 0.8000 ± 0.0780 (n=26) |
| RentalOffice.address | CoT | 87 | 86 | -- | 0.9997 | 0.7473 | -- | 1.0000 ± 0.0000 (n=26) | 0.7069 ± 0.0888 (n=26) |
| Vehicle.licensePlateNumber | CoT | 121 | 120 | -- | 0.9999 | 0.7916 | -- | 1.0000 ± 0.0000 (n=26) | 0.7339 ± 0.0893 (n=26) |
| Vehicle.registrationLastMaintenanceDate | CoT | 121 | 92 | -- | 0.9945 | 0.3840 | -- | 0.9782 ± 0.0965 (n=26) | 0.3933 ± 0.1308 (n=26) |
| Vehicle.expirationDate | CoT | 121 | 46 | -- | 0.9478 | 0.3487 | -- | 0.9336 ± 0.1330 (n=26) | 0.3648 ± 0.1156 (n=26) |
| RentalAgreement.rentalDate | CoT | 120 | 86 | -- | 0.9938 | 0.2808 | -- | 0.8905 ± 0.2959 (n=21) | 0.2117 ± 0.1654 (n=21) |
| Customer.name | CoT | 87 | 85 | -- | 0.9995 | 0.8447 | -- | 1.0000 ± 0.0000 (n=26) | 0.8684 ± 0.0458 (n=26) |
| Customer.address | CoT | 87 | 87 | -- | 1.0000 | 0.7447 | -- | 1.0000 ± 0.0000 (n=26) | 0.6507 ± 0.1556 (n=26) |
| Individual.homePhone | CoT | 48 | 48 | -- | 1.0000 | 0.4075 | -- | 1.0000 ± 0.0000 (n=12) | 0.3088 ± 0.1315 (n=12) |
| Individual.driverLicenseExpirationDate | CoT | 48 | 47 | -- | 0.9991 | 0.4395 | -- | 1.0000 ± 0.0000 (n=12) | 0.4639 ± 0.0748 (n=12) |

### videoclub

| Attribute | Strategy | Values | Distinct | Numeric across | StringEquals across | StringLv across | Numeric within | StringEquals within | StringLv within |
|---|---|---|---|---|---|---|---|---|---|
| Client.clientId | IL | 109 | 109 | 1.0000 | -- | -- | 1.0000 ± 0.0000 (n=30) | -- | -- |
| Cassette.availableCopies | IL | 154 | 15 | 0.8407 | -- | -- | 0.8900 ± 0.0717 (n=30) | -- | -- |
| Series.episode | IL | 76 | 27 | 0.8898 | -- | -- | 0.9859 ± 0.0491 (n=26) | -- | -- |
| Rental.date | IL | 89 | 89 | -- | 1.0000 | 0.4939 | -- | 1.0000 ± 0.0000 (n=27) | 0.2457 ± 0.0982 (n=27) |
| Cassette.title | IL | 154 | 123 | -- | 0.9971 | 0.8342 | -- | 0.8903 ± 0.0831 (n=30) | 0.7541 ± 0.0708 (n=30) |
| Actor.name | IL | 156 | 156 | -- | 1.0000 | 0.8366 | -- | 1.0000 ± 0.0000 (n=30) | 0.8550 ± 0.0291 (n=30) |
| Client.clientId | CoT | 90 | 60 | 0.9903 | -- | -- | 1.0000 ± 0.0000 (n=28) | -- | -- |
| Cassette.availableCopies | CoT | 169 | 19 | 0.7803 | -- | -- | 0.7185 ± 0.3539 (n=29) | -- | -- |
| Series.episode | CoT | 79 | 21 | 0.8952 | -- | -- | 0.9524 ± 0.2130 (n=21) | -- | -- |
| Rental.date | CoT | 118 | 101 | -- | 0.9965 | 0.5178 | -- | 0.9630 ± 0.1274 (n=27) | 0.3570 ± 0.2647 (n=27) |
| Cassette.title | CoT | 169 | 152 | -- | 0.9982 | 0.8579 | -- | 0.9650 ± 0.0613 (n=29) | 0.8333 ± 0.0966 (n=29) |
| Actor.name | CoT | 196 | 181 | -- | 0.9992 | 0.8432 | -- | 1.0000 ± 0.0000 (n=28) | 0.8600 ± 0.0340 (n=28) |