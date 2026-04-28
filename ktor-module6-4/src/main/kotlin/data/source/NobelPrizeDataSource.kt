//package com.example.data.source
//
//import com.example.domain.model.Laureate
//import com.example.domain.model.NobelPrize
//
//
//class NobelPrizeDataSource {
//
//    private val prizes = listOf(
//        NobelPrize(
//            awardYear = "2023",
//            category = "phy",
//            categoryFullName = "Physics",
//            prizeAmount = 11000000,
//            laureates = listOf(
//                Laureate(
//                    id = "1",
//                    fullName = "Pierre Agostini",
//                    motivation = "\"for experimental methods that generate attosecond pulses of light for the study of electron dynamics in matter\"",
//                    portraitUrl = "https://www.nobelprize.org/images/agostini-13934-portrait-medium.jpg"
//                ),
//                Laureate(
//                    id = "2",
//                    fullName = "Ferenc Krausz",
//                    motivation = "\"for experimental methods that generate attosecond pulses of light for the study of electron dynamics in matter\"",
//                    portraitUrl = "https://www.nobelprize.org/images/krausz-13942-portrait-medium.jpg"
//                ),
//                Laureate(
//                    id = "3",
//                    fullName = "Anne L'Huillier",
//                    motivation = "\"for experimental methods that generate attosecond pulses of light for the study of electron dynamics in matter\"",
//                    portraitUrl = "https://www.nobelprize.org/images/lhuillier-13939-portrait-medium.jpg"
//                )
//            )
//        ),
//        NobelPrize(
//            awardYear = "2023",
//            category = "che",
//            categoryFullName = "Chemistry",
//            prizeAmount = 11000000,
//            laureates = listOf(
//                Laureate(
//                    id = "4",
//                    fullName = "Moungi G. Bawendi",
//                    motivation = "\"for the discovery and synthesis of quantum dots\"",
//                    portraitUrl = "https://www.nobelprize.org/images/bawendi-13996-portrait-medium.jpg"
//                ),
//                Laureate(
//                    id = "5",
//                    fullName = "Louis E. Brus",
//                    motivation = "\"for the discovery and synthesis of quantum dots\"",
//                    portraitUrl = "https://www.nobelprize.org/images/brus-13999-portrait-medium.jpg"
//                ),
//                Laureate(
//                    id = "6",
//                    fullName = "Alexei I. Ekimov",
//                    motivation = "\"for the discovery and synthesis of quantum dots\"",
//                    portraitUrl = "https://www.nobelprize.org/images/ekimov-14002-portrait-medium.jpg"
//                )
//            )
//        ),
//        NobelPrize(
//            awardYear = "2023",
//            category = "med",
//            categoryFullName = "Physiology or Medicine",
//            prizeAmount = 11000000,
//            laureates = listOf(
//                Laureate(
//                    id = "7",
//                    fullName = "Katalin Karikó",
//                    motivation = "\"for their discoveries concerning nucleoside base modifications that enabled the development of effective mRNA vaccines\"",
//                    portraitUrl = "https://www.nobelprize.org/images/kariko-14031-portrait-medium.jpg"
//                ),
//                Laureate(
//                    id = "8",
//                    fullName = "Drew Weissman",
//                    motivation = "\"for their discoveries concerning nucleoside base modifications that enabled the development of effective mRNA vaccines\"",
//                    portraitUrl = "https://www.nobelprize.org/images/weissman-14034-portrait-medium.jpg"
//                )
//            )
//        ),
//        NobelPrize(
//            awardYear = "2022",
//            category = "phy",
//            categoryFullName = "Physics",
//            prizeAmount = 10000000,
//            laureates = listOf(
//                Laureate(
//                    id = "9",
//                    fullName = "Alain Aspect",
//                    motivation = "\"for experiments with entangled photons, establishing the violation of Bell inequalities and pioneering quantum information science\"",
//                    portraitUrl = "https://www.nobelprize.org/images/aspect-14051-portrait-medium.jpg"
//                ),
//                Laureate(
//                    id = "10",
//                    fullName = "John F. Clauser",
//                    motivation = "\"for experiments with entangled photons, establishing the violation of Bell inequalities and pioneering quantum information science\"",
//                    portraitUrl = "https://www.nobelprize.org/images/clauser-14054-portrait-medium.jpg"
//                ),
//                Laureate(
//                    id = "11",
//                    fullName = "Anton Zeilinger",
//                    motivation = "\"for experiments with entangled photons, establishing the violation of Bell inequalities and pioneering quantum information science\"",
//                    portraitUrl = "https://www.nobelprize.org/images/zeilinger-14057-portrait-medium.jpg"
//                )
//            )
//        ),
//        NobelPrize(
//            awardYear = "2022",
//            category = "che",
//            categoryFullName = "Chemistry",
//            prizeAmount = 10000000,
//            laureates = listOf(
//                Laureate(
//                    id = "12",
//                    fullName = "Carolyn R. Bertozzi",
//                    motivation = "\"for the development of click chemistry and bioorthogonal chemistry\"",
//                    portraitUrl = "https://www.nobelprize.org/images/bertozzi-14066-portrait-medium.jpg"
//                ),
//                Laureate(
//                    id = "13",
//                    fullName = "Morten Meldal",
//                    motivation = "\"for the development of click chemistry and bioorthogonal chemistry\"",
//                    portraitUrl = "https://www.nobelprize.org/images/meldal-14072-portrait-medium.jpg"
//                ),
//                Laureate(
//                    id = "14",
//                    fullName = "K. Barry Sharpless",
//                    motivation = "\"for the development of click chemistry and bioorthogonal chemistry\"",
//                    portraitUrl = "https://www.nobelprize.org/images/sharpless-14075-portrait-medium.jpg"
//                )
//            )
//        ),
//        NobelPrize(
//            awardYear = "2021",
//            category = "lit",
//            categoryFullName = "Literature",
//            prizeAmount = 10000000,
//            laureates = listOf(
//                Laureate(
//                    id = "15",
//                    fullName = "Abdulrazak Gurnah",
//                    motivation = "\"for his uncompromising and compassionate penetration of the effects of colonialism and the fate of the refugee in the gulf between cultures and continents\"",
//                    portraitUrl = "https://www.nobelprize.org/images/gurnah-14104-portrait-medium.jpg"
//                )
//            )
//        ),
//        NobelPrize(
//            awardYear = "2021",
//            category = "pea",
//            categoryFullName = "Peace",
//            prizeAmount = 10000000,
//            laureates = listOf(
//                Laureate(
//                    id = "16",
//                    fullName = "Maria Ressa",
//                    motivation = "\"for their efforts to safeguard freedom of expression, which is a precondition for democracy and lasting peace\"",
//                    portraitUrl = "https://www.nobelprize.org/images/ressa-14110-portrait-medium.jpg"
//                ),
//                Laureate(
//                    id = "17",
//                    fullName = "Dmitry Muratov",
//                    motivation = "\"for their efforts to safeguard freedom of expression, which is a precondition for democracy and lasting peace\"",
//                    portraitUrl = "https://www.nobelprize.org/images/muratov-14113-portrait-medium.jpg"
//                )
//            )
//        )
//    )
//
//    fun getAllPrizes(): List<NobelPrize> = prizes
//
//    fun findPrizeByYearAndCategory(year: String, category: String): NobelPrize? =
//        prizes.find { it.awardYear == year && it.category == category }
//}