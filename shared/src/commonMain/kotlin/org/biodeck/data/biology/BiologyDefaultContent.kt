/*
 * Copyright (c) 2026 BioDeck Contributors
 *
 * This file is part of BioDeck - Material 3 biology learning and focus companion.
 *
 * BioDeck is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 */

package org.biodeck.data.biology

import org.biodeck.data.TopicShape

object BiologyDefaultContent {

    val units: List<BiologyUnit> = listOf(
        // ==========================================
        // CLASS 9: FOUNDATIONAL LIFE SCIENCE
        // ==========================================
        BiologyUnit(
            id = "unit_c9_cells",
            title = "Cell Structure & Functions",
            subtitle = "The Fundamental Unit of Life",
            description = "Explore foundational cytology: the cell theory, prokaryotes vs eukaryotes, and organelle division sourced from OpenStax K-12 Science.",
            orderIndex = 1,
            colorHex = 0xFF4C662BL, // Sage green
            shape = TopicShape.FLOWER,
            iconKey = "cell",
            gradeLevel = GradeLevel.CLASS_9
        ),
        BiologyUnit(
            id = "unit_c9_tissues",
            title = "Tissues & Cellular Organization",
            subtitle = "Plant & Animal Histology",
            description = "Master plant meristematic and permanent tissues, and animal epithelial, connective, muscular, and nervous tissues.",
            orderIndex = 2,
            colorHex = 0xFF2E6B4DL, // Forest green
            shape = TopicShape.SUNNY,
            iconKey = "leaf",
            gradeLevel = GradeLevel.CLASS_9
        ),
        BiologyUnit(
            id = "unit_c9_diversity",
            title = "Diversity in Living Organisms",
            subtitle = "Biological Classification",
            description = "Investigate the five kingdoms of life, binomial nomenclature, taxonomy, and evolutionary hierarchy.",
            orderIndex = 3,
            colorHex = 0xFF5F6200L, // Olive
            shape = TopicShape.CLOVER_4_LEAF,
            iconKey = "tree",
            gradeLevel = GradeLevel.CLASS_9
        ),

        // ==========================================
        // CLASS 10: FOUNDATIONAL LIFE SCIENCE
        // ==========================================
        BiologyUnit(
            id = "unit_c10_life_processes",
            title = "Life Processes & Nutrition",
            subtitle = "Respiration, Circulation & Excretion",
            description = "Examine autotrophic and heterotrophic nutrition, human respiration, double circulation, and renal excretion.",
            orderIndex = 1,
            colorHex = 0xFF9E4731L, // Terracotta
            shape = TopicShape.HEART,
            iconKey = "heart",
            gradeLevel = GradeLevel.CLASS_10
        ),
        BiologyUnit(
            id = "unit_c10_control_resources",
            title = "Control & Natural Resources",
            subtitle = "Coordination & Conservation",
            description = "Study the human nervous system, reflex arcs, plant hormones (auxins, gibberellins), and sustainable natural resource management.",
            orderIndex = 2,
            colorHex = 0xFF3D6657L, // Deep teal
            shape = TopicShape.COOKIE_7_SIDED,
            iconKey = "leaf",
            gradeLevel = GradeLevel.CLASS_10
        ),
        BiologyUnit(
            id = "unit_c10_heredity",
            title = "Heredity & Evolution Principles",
            subtitle = "Mendelian Rules & Variation",
            description = "Analyze Mendel's monohybrid and dihybrid crosses, sex determination in humans, and fundamental natural selection.",
            orderIndex = 3,
            colorHex = 0xFF7D5260L, // Rose
            shape = TopicShape.PENTAGON,
            iconKey = "dna",
            gradeLevel = GradeLevel.CLASS_10
        ),

        // ==========================================
        // CLASS 11 / AP BIOLOGY: ADVANCED BIOLOGY
        // ==========================================
        BiologyUnit(
            id = "unit_cells",
            title = "Biomolecules & Cell Biochemistry",
            subtitle = "Macromolecules & Bioenergetics",
            description = "Explore cellular architecture, macromolecular biochemistry, membrane transport, and bioenergetic pathways sourced from OpenStax K-12 & LibreTexts.",
            orderIndex = 1,
            colorHex = 0xFF4C662BL, // Sage green
            shape = TopicShape.FLOWER,
            iconKey = "cell",
            gradeLevel = GradeLevel.CLASS_11
        ),
        BiologyUnit(
            id = "unit_botany",
            title = "Botany & Plant Physiology",
            subtitle = "Vascular Transport & Photosynthesis",
            description = "Examine plant anatomy, vascular transport, photosynthesis adaptations, phytohormones, and angiosperm reproduction.",
            orderIndex = 2,
            colorHex = 0xFF2E6B4DL, // Forest green
            shape = TopicShape.SUNNY,
            iconKey = "leaf",
            gradeLevel = GradeLevel.CLASS_11
        ),
        BiologyUnit(
            id = "unit_physiology",
            title = "Animal & Human Physiology",
            subtitle = "Neural & Cardiovascular Systems",
            description = "Analyze neurobiology, cardiovascular dynamics, renal osmoregulation, endocrine signaling, and immunological defenses.",
            orderIndex = 3,
            colorHex = 0xFF9E4731L, // Terracotta
            shape = TopicShape.HEART,
            iconKey = "heart",
            gradeLevel = GradeLevel.CLASS_11
        ),

        // ==========================================
        // CLASS 12 / COLLEGE PREP: ADVANCED BIOLOGY
        // ==========================================
        BiologyUnit(
            id = "unit_genetics",
            title = "Genetics & Molecular Biology",
            subtitle = "Heredity, DNA & Expression",
            description = "Master DNA replication, transcription, translational kinetics, Mendelian heredity, and modern biotechnology.",
            orderIndex = 1,
            colorHex = 0xFF3F5F90L, // Slate blue
            shape = TopicShape.COOKIE_7_SIDED,
            iconKey = "dna",
            gradeLevel = GradeLevel.CLASS_12
        ),
        BiologyUnit(
            id = "unit_biotechnology",
            title = "Biotechnology: Principles & Tools",
            subtitle = "Recombinant DNA & Gene Editing",
            description = "Master restriction enzymes, cloning vectors, PCR amplification, agarose gel electrophoresis, and CRISPR-Cas9 applications.",
            orderIndex = 2,
            colorHex = 0xFF6750A4L, // Deep lavender
            shape = TopicShape.COOKIE_9_SIDED,
            iconKey = "cell",
            gradeLevel = GradeLevel.CLASS_12
        ),
        BiologyUnit(
            id = "unit_evolution",
            title = "Evolution, Ecology & Ecosystems",
            subtitle = "Populations & Energy Dynamics",
            description = "Investigate natural selection, population genetics, phylogenetic cladistics, and ecosystem biogeochemical cycles.",
            orderIndex = 3,
            colorHex = 0xFF7D5260L, // Warm rose
            shape = TopicShape.CLOVER_4_LEAF,
            iconKey = "tree",
            gradeLevel = GradeLevel.CLASS_12
        )
    )

    val chapters: List<BiologyChapter> = listOf(
        // ==========================================
        // CLASS 9 CHAPTERS
        // ==========================================
        BiologyChapter(
            id = "ch_c9_cell_theory",
            unitId = "unit_c9_cells",
            title = "Cell Theory & Cellular Architecture",
            summary = "Fundamental tenets of cell theory and comparative morphology of prokaryotic and eukaryotic cells.",
            estimatedMinutes = 10,
            orderIndex = 1,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Cell Theory", "Prokaryote", "Eukaryote", "Plasma Membrane", "Nucleus"),
            gradeLevel = GradeLevel.CLASS_9,
            markdownContent = """
# Cell Theory & Cellular Architecture
*Sourced from OpenStax K-12 Science: Life Sciences*

## 1. Tenets of the Cell Theory
The cell is the basic functional and structural unit of all living organisms. Classical cell theory was formulated by Schleiden, Schwann, and Virchow:
1. All living organisms are composed of one or more cells.
2. The cell is the most fundamental unit of life and structure.
3. All cells arise strictly from pre-existing cells through division (*omnis cellula-e-cellula*).

---

## 2. Prokaryotes vs. Eukaryotes
Organisms belong to two fundamental cytological structural plans:
- **Prokaryotes (Bacteria & Archaea):** Lack membrane-delimited nuclei; circular DNA resides in an open nucleoid region. Ribosomes are 70S.
- **Eukaryotes (Plants, Animals, Fungi, Protists):** Contain membrane-bound nuclei harboring linear chromosomes, along with specialized membrane-enclosed organelles. Ribosomes are 80S.

---

## 3. The Plasma Membrane
The plasma membrane is a selectively permeable phospholipid bilayer with embedded integral and peripheral proteins. It regulates the influx of nutrients and the efflux of metabolic waste.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_c9_organelles",
            unitId = "unit_c9_cells",
            title = "Organelles & Division Dynamics",
            summary = "Functional roles of mitochondria, chloroplasts, endoplasmic reticulum, and the stages of mitotic cell division.",
            estimatedMinutes = 12,
            orderIndex = 2,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Mitochondria", "Chloroplasts", "Endoplasmic Reticulum", "Golgi Apparatus", "Mitosis"),
            gradeLevel = GradeLevel.CLASS_9,
            markdownContent = """
# Organelles & Division Dynamics
*Sourced from OpenStax K-12 Science: Life Sciences*

## 1. Cellular Powerhouses & Synthesis
- **Mitochondria:** Double-membraned organelles synthesizing adenosine triphosphate (ATP) through cellular respiration.
- **Chloroplasts:** Found exclusively in plant and algal cells; contain chlorophyll pigments that capture photon energy for photosynthesis.
- **Endoplasmic Reticulum (ER):** Rough ER synthesizes and folds secretable proteins; Smooth ER specializes in lipid synthesis and detoxification.

---

## 2. Waste Management & Packaging
- **Golgi Apparatus:** Modifies, packages, and sorts macromolecules into vesicles for targeted delivery.
- **Lysosomes:** Contain hydrolytic enzymes operating at acidic pH to digest cellular debris and foreign pathogens.

---

## 3. Mitotic Cell Division
Mitosis produces two genetically identical diploid daughter cells for growth and tissue repair, proceeding through Prophase, Metaphase, Anaphase, and Telophase.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_c9_plant_tissues",
            unitId = "unit_c9_tissues",
            title = "Plant Tissues: Meristematic & Permanent",
            summary = "Apical, lateral, and intercalary meristems, alongside parenchyma, collenchyma, and sclerenchyma permanent tissues.",
            estimatedMinutes = 11,
            orderIndex = 1,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Meristem", "Parenchyma", "Collenchyma", "Sclerenchyma", "Xylem & Phloem"),
            gradeLevel = GradeLevel.CLASS_9,
            markdownContent = """
# Plant Tissues: Meristematic & Permanent
*Sourced from OpenStax K-12 Science: Life Sciences*

## 1. Meristematic Tissues
Meristematic tissues consist of undifferentiated, actively dividing cells responsible for primary and secondary growth:
- **Apical Meristem:** Located at growing root and shoot tips; responsible for lengthening (primary growth).
- **Lateral Meristem (Cambium):** Increases the girth and diameter of stems and roots (secondary growth).
- **Intercalary Meristem:** Located at the base of leaves or internodes (e.g., grasses).

---

## 2. Simple Permanent Tissues
- **Parenchyma:** Thin-walled living cells performing photosynthesis, food storage, and buoyancy (aerenchyma).
- **Collenchyma:** Living elongated cells with uneven pectin cell wall thickenings providing mechanical flexibility.
- **Sclerenchyma:** Dead cells with heavily lignified secondary walls providing rigid structural support (fibers and sclereids).

---

## 3. Complex Conducting Tissues
- **Xylem:** Transports water and dissolved minerals unidirectionally from roots to leaves.
- **Phloem:** Translocates organic sucrose bidirectionally from photosynthetic sources to metabolic sinks.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_c9_animal_tissues",
            unitId = "unit_c9_tissues",
            title = "Animal Tissues: Epithelial, Connective & Muscular",
            summary = "Epithelial coverings, connective matrices (bone, cartilage, blood), and muscular contractions.",
            estimatedMinutes = 11,
            orderIndex = 2,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Epithelium", "Connective Tissue", "Adipose", "Smooth Muscle", "Neuron"),
            gradeLevel = GradeLevel.CLASS_9,
            markdownContent = """
# Animal Tissues: Epithelial, Connective & Muscular
*Sourced from OpenStax K-12 Science: Life Sciences*

## 1. Epithelial Tissue
Forms protective barriers covering body surfaces and lining internal cavities. Types include squamous (diffusion), cuboidal (secretion), columnar (absorption), and ciliated epithelium.

---

## 2. Connective Tissue
Supports and binds other body tissues together within an extracellular matrix:
- **Areolar & Adipose:** Cushions organs and stores lipid energy reserves.
- **Bone & Cartilage:** Rigid and flexible skeletal frameworks.
- **Blood:** Fluid connective tissue with plasma transporting RBCs, WBCs, and platelets.

---

## 3. Muscular & Nervous Tissues
- **Muscular Tissue:** Striated skeletal (voluntary), cardiac (involuntary branching), and smooth unstriated (involuntary visceral organs).
- **Nervous Tissue:** Composed of neurons specialized for electrical impulse transmission across synapses.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_c9_classification",
            unitId = "unit_c9_diversity",
            title = "Five Kingdom Classification & Taxonomy",
            summary = "Whittaker's five kingdom system: Monera, Protista, Fungi, Plantae, and Animalia with binomial nomenclature.",
            estimatedMinutes = 12,
            orderIndex = 1,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Five Kingdoms", "Monera", "Protista", "Fungi", "Binomial Nomenclature"),
            gradeLevel = GradeLevel.CLASS_9,
            markdownContent = """
# Five Kingdom Classification & Taxonomy
*Sourced from OpenStax K-12 Science: Life Sciences*

## 1. Whittaker's Five Kingdoms
Organisms are classified based on cellular complexity, body organization, and mode of nutrition:
1. **Monera:** Prokaryotic unicellular organisms (bacteria and cyanobacteria).
2. **Protista:** Eukaryotic unicellular organisms (Amoeba, Paramecium, Euglena).
3. **Fungi:** Heterotrophic saprophytic eukaryotes with chitinous cell walls.
4. **Plantae:** Autotrophic multicellular eukaryotes with cellulose cell walls.
5. **Animalia:** Heterotrophic multicellular eukaryotes lacking cell walls.

---

## 2. Binomial Nomenclature
Introduced by Carl Linnaeus, every organism is identified by a two-part Latinized scientific name: *Genus* (capitalized) followed by *species* (lowercase), italicized in print.
            """.trimIndent()
        ),

        // ==========================================
        // CLASS 10 CHAPTERS
        // ==========================================
        BiologyChapter(
            id = "ch_c10_nutrition_respiration",
            unitId = "unit_c10_life_processes",
            title = "Nutrition, Photosynthesis & Gas Exchange",
            summary = "Autotrophic light reactions, dark reactions, human digestive enzymes, and aerobic vs anaerobic respiration pathways.",
            estimatedMinutes = 13,
            orderIndex = 1,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Photosynthesis", "Chlorophyll", "Alimentary Canal", "Glycolysis", "Aerobic Respiration"),
            gradeLevel = GradeLevel.CLASS_10,
            markdownContent = """
# Nutrition, Photosynthesis & Gas Exchange
*Sourced from OpenStax K-12 Science: Life Sciences*

## 1. Autotrophic Nutrition in Plants
Photosynthesis converts solar electromagnetic energy into chemical potential energy stored in glucose:
6CO₂ + 6H₂O + Solar Energy → C₆H₁₂O₆ + 6O₂

1. Absorption of light energy by chlorophyll in thylakoids.
2. Photolysis of water releasing O₂ and reducing NADP⁺ to NADPH.
3. Enzymatic reduction of CO₂ to carbohydrates via the Calvin Cycle in the stroma.

---

## 2. Human Heterotrophic Digestion
- **Mouth:** Salivary amylase breaks starch into maltose.
- **Stomach:** Hydrochloric acid (HCl) creates pH ~1.5–2.0, activating pepsin for protein breakdown.
- **Small Intestine:** Bile emulsifies fats; pancreatic lipase, trypsin, and amylase complete macromolecular digestion.

---

## 3. Cellular Respiration
Aerobic cellular respiration occurs in the presence of oxygen:
C₆H₁₂O₆ + 6O₂ → 6CO₂ + 6H₂O + 30–32 ATP
Under anaerobic conditions, yeast produces ethanol and CO₂, while fatigued skeletal muscles reduce pyruvate to lactic acid.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_c10_transport_excretion",
            unitId = "unit_c10_life_processes",
            title = "Transportation & Human Excretory System",
            summary = "Double circulation in the four-chambered human heart and nephron filtration in the kidneys.",
            estimatedMinutes = 12,
            orderIndex = 2,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Double Circulation", "Heart Valves", "Hemoglobin", "Nephron", "Ultrafiltration"),
            gradeLevel = GradeLevel.CLASS_10,
            markdownContent = """
# Transportation & Human Excretory System
*Sourced from OpenStax K-12 Science: Life Sciences*

## 1. Human Double Circulation
Blood passes twice through the four-chambered heart during each complete body circuit:
- **Pulmonary Circuit:** Right ventricle pumps deoxygenated blood to lungs via pulmonary arteries; oxygenated blood returns via pulmonary veins to the left atrium.
- **Systemic Circuit:** Left ventricle pumps oxygenated blood under high pressure into the aorta to supply body tissues.

---

## 2. Kidney Architecture & Nephron Function
The nephron is the structural and functional unit of renal excretion:
1. **Ultrafiltration:** Glomerular capillaries filter blood into Bowman's capsule under hydrostatic pressure.
2. **Selective Reabsorption:** Proximal convoluted tubule (PCT) reabsorbs 100% of glucose, amino acids, and major electrolytes.
3. **Tubular Secretion:** Distal convoluted tubule regulates potassium, proton, and osmotic fluid balance.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_c10_nervous_reflex",
            unitId = "unit_c10_control_resources",
            title = "Nervous Coordination & Reflex Arcs",
            summary = "Central vs peripheral nervous systems, synaptic neurotransmission, reflex arcs, and plant phytohormones.",
            estimatedMinutes = 11,
            orderIndex = 1,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Neuron", "Synapse", "Reflex Arc", "Auxin", "Phytohormone"),
            gradeLevel = GradeLevel.CLASS_10,
            markdownContent = """
# Nervous Coordination & Reflex Arcs
*Sourced from OpenStax K-12 Science: Life Sciences*

## 1. The Neuron & Reflex Arc
The reflex arc provides rapid, involuntary survival responses without immediate cerebral cortex delay:
Receptor → Sensory Neuron → Spinal Relay Interneuron → Motor Neuron → Effector Muscle

---

## 2. Phytohormones in Plants
- **Auxins:** Promote cell elongation and phototropic curvature toward light sources.
- **Gibberellins:** Induce stem elongation and break seed dormancy.
- **Cytokinins:** Promote active cell division and delay leaf senescence.
- **Abscisic Acid (ABA):** Stress hormone triggering stomatal closure during drought.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_c10_natural_resources",
            unitId = "unit_c10_control_resources",
            title = "Sustainable Management of Natural Resources",
            summary = "Conservation principles, forest ecosystems, water harvesting, and the 5 R's of environmental sustainability.",
            estimatedMinutes = 10,
            orderIndex = 2,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Sustainability", "5 R's", "Water Harvesting", "Ecosystem Conservation"),
            gradeLevel = GradeLevel.CLASS_10,
            markdownContent = """
# Sustainable Management of Natural Resources
*Sourced from OpenStax K-12 Science: Life Sciences*

## 1. The Five R's of Conservation
1. **Refuse:** Say no to environmentally harmful, single-use non-biodegradable plastics.
2. **Reduce:** Minimize unnecessary resource consumption and energy waste.
3. **Reuse:** Utilize items multiple times rather than discarding after a single use.
4. **Repurpose:** Convert discarded containers into functional planters and storage tools.
5. **Recycle:** Process recyclable glass, plastic, and paper into new products.

---

## 2. Watershed & Forest Management
Sustainable community watershed management recharges depleting groundwater aquifers and maintains soil biodiversity.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_c10_heredity_rules",
            unitId = "unit_c10_heredity",
            title = "Mendel's Laws of Heredity & Sex Determination",
            summary = "Mendel's monohybrid and dihybrid crosses, dominant and recessive alleles, and XY chromosomal sex determination.",
            estimatedMinutes = 12,
            orderIndex = 1,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Law of Segregation", "Independent Assortment", "Genotype vs Phenotype", "Sex Chromosomes"),
            gradeLevel = GradeLevel.CLASS_10,
            markdownContent = """
# Mendel's Laws of Heredity & Sex Determination
*Sourced from OpenStax K-12 Science: Life Sciences*

## 1. Mendel's Principles of Inheritance
- **Law of Dominance:** In a heterozygote, the dominant allele masks the phenotypic expression of the recessive allele.
- **Law of Segregation:** Allele pairs separate during gametogenesis, so each gamete carries only one allele for each gene.
- **Monohybrid Phenotypic Ratio:** 3 dominant : 1 recessive in the F2 generation.
- **Dihybrid Phenotypic Ratio:** 9:3:3:1 in the F2 generation.

---

## 2. Sex Determination in Humans
Humans have 23 chromosome pairs (22 autosomes + 1 sex chromosome pair). Females are XX (homogametic); males are XY (heterogametic). Fertilizing sperm determines the offspring's genetic sex (50% probability XX, 50% probability XY).
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_c10_speciation",
            unitId = "unit_c10_heredity",
            title = "Variation, Natural Selection & Speciation",
            summary = "Genetic variation, natural selection pressures, geographic isolation, and the formation of distinct biological species.",
            estimatedMinutes = 11,
            orderIndex = 2,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Variation", "Natural Selection", "Geographic Isolation", "Speciation"),
            gradeLevel = GradeLevel.CLASS_10,
            markdownContent = """
# Variation, Natural Selection & Speciation
*Sourced from OpenStax K-12 Science: Life Sciences*

## 1. Origin of Heritable Variation
Genetic diversity arises from DNA replication mutations, homologous crossing-over in meiosis, and independent chromosomal assortment. Heritable variations offering reproductive advantages are favored by natural selection.

---

## 2. Mechanisms of Speciation
Speciation occurs when populations of an ancestral species diverge genetically and become reproductively isolated:
1. **Geographic Isolation:** Physical barriers (rivers, mountain ranges) divide a population into non-interbreeding demes.
2. **Genetic Drift & Mutation:** Accumulation of distinct mutations over generations.
3. **Reproductive Isolation:** Inability to produce fertile offspring when reunited.
            """.trimIndent()
        ),

        // ==========================================
        // CLASS 11 / AP BIOLOGY CHAPTERS
        // ==========================================
        BiologyChapter(
            id = "ch_cell_structure",
            unitId = "unit_cells",
            title = "Cell Structure & Organelle Dynamics",
            summary = "Comparative analysis of prokaryotic vs eukaryotic cytology and the endomembrane system.",
            estimatedMinutes = 12,
            orderIndex = 1,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Endomembrane System", "Mitochondria", "Ribosomes", "Cytoskeleton", "Lysosomes"),
            gradeLevel = GradeLevel.CLASS_11,
            markdownContent = """
# Cell Structure & Organelle Dynamics
*Sourced from OpenStax K-12 Science & LibreTexts General Biology*

## 1. The Cellular Unit of Life
All living organisms consist of one or more cells—the foundational structural and functional units of biology. The unified cell theory posits that:
1. All living entities comprise one or more cells.
2. The cell is the basic structural unit of biological organization.
3. New cells arise exclusively from pre-existing cells through division.

Cells fall into two evolutionary lineages:
- **Prokaryotes (Bacteria & Archaea):** Lack membrane-delimited nuclei; genetic material resides in a concentrated nucleoid. Ribosomes are 70S (comprising 50S and 30S subunits).
- **Eukaryotes (Protists, Fungi, Plants, Animals):** Contain membrane-bound nuclei harboring linear chromosomes, along with extensive membrane-enclosed organelles. Ribosomes are 80S (60S and 40S subunits).

---

## 2. The Endomembrane System
The endomembrane system forms a dynamic, interconnected network governing protein sorting, lipid synthesis, and metabolic transport:
- **Nuclear Envelope:** A dual-lipid bilayer perforated by nuclear pore complexes governing nucleocytoplasmic transport.
- **Rough Endoplasmic Reticulum (RER):** Densely studded with 80S ribosomes; specializes in the cotranslational translocation and folding of secretable, transmembrane, and lysosomal proteins.
- **Smooth Endoplasmic Reticulum (SER):** Devoid of ribosomes; primary locus for phospholipid and steroid hormone biosynthesis, glycogen breakdown, and Ca²⁺ sequestration (sarcoplasmic reticulum).
- **Golgi Complex:** Polarized cisternae (cis-entry, medial, trans-exit) catalyzing post-translational modifications (e.g., N-linked oligosaccharide trimming and O-linked glycosylation).
- **Lysosomes & Peroxisomes:** Lysosomes maintain an acidic luminal pH (~4.5–5.0) via vacuolar H⁺-ATPases, housing acid hydrolases for autophagy and phagocytosis. Peroxisomes carry out beta-oxidation of fatty acids and quench reactive peroxide via catalase.

---

## 3. Semiautonomous Organelles & Endosymbiotic Theory
Mitochondria and chloroplasts replicate independently via binary fission and maintain their own circular genomes and 70S bacterial-like ribosomes, confirming their endosymbiotic origins.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_membrane_transport",
            unitId = "unit_cells",
            title = "Membrane Transport & Cellular Signaling",
            summary = "Thermodynamics of lipid bilayers, active transport mechanisms, and GPCR signal transduction.",
            estimatedMinutes = 14,
            orderIndex = 2,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Fluid Mosaic Model", "Na+/K+ ATPase", "Facilitated Diffusion", "Secondary Messenger", "G-Protein Coupled Receptors"),
            gradeLevel = GradeLevel.CLASS_11,
            markdownContent = """
# Membrane Transport & Cellular Signaling
*Sourced from OpenStax K-12 Science & LibreTexts General Biology*

## 1. Biophysical Architecture of the Plasma Membrane
The Singer-Nicolson **Fluid Mosaic Model** depicts the plasma membrane as an amphipathic phospholipid bilayer with laterally moving integral and peripheral proteins.
- **Phospholipid Dynamics:** Saturated fatty acid acyl chains pack tightly into a gel-like phase, while cis-unsaturated fatty acids create kinks that increase membrane fluidity.
- **Cholesterol as Fluidity Buffer:** Restrains excessive hydrocarbon movement at warm physiological temperatures while hindering close packing and freezing at low temperatures.

---

## 2. Thermodynamics of Membrane Transport
- **Passive Transport:** Movement driven down thermodynamic chemical or electrochemical gradients without ATP hydrolysis.
  - *Simple Diffusion:* Small nonpolar solutes (O₂, CO₂, steroid hormones).
  - *Facilitated Diffusion:* Hydrophilic solutes passing through stereospecific uniporters (e.g., GLUT1) or gated ion channels.
- **Active Transport:** Endergonic transport of solutes against electrochemical gradients.
  - *Primary Active Transport:* Directly couples ATP cleavage to endergonic transport. Archetype: **Na⁺/K⁺-ATPase** pumps 3 Na⁺ out and 2 K⁺ in per ATP hydrolyzed, establishing negative resting membrane potentials and osmotic stability.
  - *Secondary Active Transport (Cotransport):* Utilizes the electrochemical potential energy stored in an established primary gradient (e.g., Na⁺/glucose symporter SGLT1).

---

## 3. Signal Transduction & Second Messengers
Extracellular ligands bind cell-surface G-Protein Coupled Receptors (GPCRs), triggering GDP-to-GTP exchange on the Gα subunit. Gα activates adenylyl cyclase, converting ATP into cyclic AMP (cAMP), which activates Protein Kinase A (PKA).
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_cellular_respiration",
            unitId = "unit_cells",
            title = "Cellular Respiration & Bioenergetics",
            summary = "Chemiosmotic ATP synthesis, oxidative phosphorylation, the citric acid cycle, and metabolic regulation.",
            estimatedMinutes = 15,
            orderIndex = 3,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Glycolysis", "Citric Acid Cycle", "Chemiosmosis", "ATP Synthase", "Electron Transport Chain"),
            gradeLevel = GradeLevel.CLASS_11,
            markdownContent = """
# Cellular Respiration & Bioenergetics
*Sourced from OpenStax K-12 Science & LibreTexts General Biology*

## 1. Stoichiometric Overview
Aerobic cellular respiration converts chemical potential energy from glucose into bioavailable adenosine triphosphate (ATP):
C₆H₁₂O₆ + 6O₂ → 6CO₂ + 6H₂O + 30–32 ATP

The process occurs across four sequential stages:
1. **Glycolysis (Cytosol):** 1 Glucose → 2 Pyruvate + 2 ATP (net) + 2 NADH.
2. **Pyruvate Oxidation (Mitochondrial Matrix):** 2 Pyruvate → 2 Acetyl-CoA + 2 CO₂ + 2 NADH.
3. **Citric Acid (Krebs) Cycle (Matrix):** 2 Acetyl-CoA → 4 CO₂ + 6 NADH + 2 FADH₂ + 2 GTP (ATP).
4. **Oxidative Phosphorylation (Inner Mitochondrial Membrane):** Electron transport chain drives chemiosmotic proton pumping.

---

## 2. Electron Transport & Chemiosmosis
Electrons from NADH and FADH₂ cascade through Complexes I, II, III, and IV, transferring ultimately to oxygen (the terminal electron acceptor, forming H₂O).
- Protons are pumped from the matrix into the intermembrane space, generating an electrochemical proton-motive force.
- **ATP Synthase (Complex V):** Protons flux back through the membrane-spanning F₀ rotor, rotating the catalytic F₁ headpiece to synthesize ATP from ADP and inorganic phosphate (Pᵢ).
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_plant_tissues",
            unitId = "unit_botany",
            title = "Plant Histology & Transpiration Dynamics",
            summary = "Xylem and phloem architecture, cohesion-tension theory, and pressure-flow bulk translocation.",
            estimatedMinutes = 12,
            orderIndex = 1,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Xylem Tracheids", "Vessels", "Phloem Sieve Tubes", "Cohesion-Tension", "Stomata"),
            gradeLevel = GradeLevel.CLASS_11,
            markdownContent = """
# Plant Histology & Transpiration Dynamics
*Sourced from OpenStax K-12 Science & LibreTexts General Biology*

## 1. Cohesion-Tension Mechanism of Xylem Sap
Water ascends through non-living xylem vessel elements and tracheids driven by negative pressure (tension) generated by solar transpiration:
1. **Stomatal Evaporation:** Water vapor diffuses out of open stomata from mesophyll cell walls.
2. **Negative Hydrostatic Tension:** Meniscus curvature generates tensile suction in the xylem conduit (negative water potential Ψ_w).
3. **Cohesion & Adhesion:** Hydrogen bonding between water molecules (cohesion) prevents breaks in the continuous column, while adhesion to hydrophilic xylem walls resists gravity.
4. **Soil-to-Atmosphere Gradient:** Water flows passively down continuous gradients:
   Ψ_soil > Ψ_root > Ψ_stem > Ψ_leaf > Ψ_atmosphere

---

## 2. Pressure-Flow Hypothesis of Phloem Transport
Sugars (primarily sucrose) translocate from photosynthetic **sources** to metabolic **sinks**:
- **Phloem Loading:** H⁺/sucrose symporters actively load sucrose into companion cells, lowering solute potential (Ψ_s).
- **Osmotic Water Influx:** Water fluxes from adjacent xylem into phloem sieve tubes, driving up turgor pressure (Ψ_p).
- **Bulk Flow:** Hydrostatic pressure differential pushes sap toward sinks, where sugars are unloaded.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_photosynthesis_transport",
            unitId = "unit_botany",
            title = "Photosynthesis & C3/C4 Adaptations",
            summary = "Light-dependent Z-scheme, photolysis of water, Calvin cycle, and photorespiration bypasses in C4 and CAM plants.",
            estimatedMinutes = 14,
            orderIndex = 2,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Calvin Cycle", "RuBisCO", "C4 Pathway", "Kranz Anatomy", "CAM Photosynthesis"),
            gradeLevel = GradeLevel.CLASS_11,
            markdownContent = """
# Photosynthesis & C3/C4 Adaptations
*Sourced from OpenStax K-12 Science & LibreTexts General Biology*

## 1. Photochemical Light Reactions
Light reactions in the thylakoid membrane capture solar photons:
- **Photosystem II (P680):** Photolysis of water generates electrons, protons (H⁺), and molecular oxygen (O₂).
- **Photosystem I (P700):** Transfers electrons to ferredoxin-NADP⁺ reductase to produce NADPH.
- **Proton Gradient:** Generates ATP across the thylakoid membrane into the stroma via photophosphorylation.

---

## 2. The Calvin Cycle (Light-Independent Reactions)
In the stroma, RuBisCO fixes CO₂ onto ribulose-1,5-bisphosphate (RuBP) to form 3-PGA, which is reduced to G3P using NADPH and ATP.

---

## 3. C4 & CAM Adaptations
To avoid wasteful photorespiration in hot, arid climates:
- **C4 Plants (Corn, Sugarcane):** Utilize Kranz anatomy; PEP carboxylase fixes CO₂ into oxaloacetate in mesophyll cells, releasing CO₂ into bundle-sheath cells for RuBisCO.
- **CAM Plants (Cacti, Pineapple):** Open stomata at night to fix CO₂ into malic acid, closing stomata during day to conserve water.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_neurobiology",
            unitId = "unit_physiology",
            title = "Action Potentials & Synaptic Transmission",
            summary = "Biophysics of resting potentials, voltage-gated ion channels, and chemical neurotransmitter release.",
            estimatedMinutes = 14,
            orderIndex = 1,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Resting Potential", "Action Potential", "Voltage-Gated Na+ Channels", "Neurotransmitter", "Synapse"),
            gradeLevel = GradeLevel.CLASS_11,
            markdownContent = """
# Action Potentials & Synaptic Transmission
*Sourced from OpenStax K-12 Science & LibreTexts General Biology*

## 1. Biophysics of the Resting Membrane Potential
Excitable neuronal membranes maintain a polarized resting potential (V_m ≈ -70 mV):
- **Electrogenic Na⁺/K⁺-ATPase:** Pumps 3 Na⁺ out and 2 K⁺ in per ATP hydrolyzed.
- **K⁺ Leak Channels:** High resting permeability to K⁺ drives V_m near the potassium Nernst potential (-90 mV).

---

## 2. Phases of the Action Potential
The action potential is an all-or-none depolarizing wave triggered when membrane potential reaches threshold (≈ -55 mV):
1. **Depolarization:** Voltage-gated Na⁺ channels open; inward Na⁺ influx drives V_m toward +30 mV.
2. **Repolarization:** Na⁺ channels inactivate; delayed-rectifier voltage-gated K⁺ channels open, permitting massive K⁺ efflux.
3. **Hyperpolarization:** Sustained K⁺ conductance drives V_m toward -80 to -90 mV before leak channels restore resting baseline.

---

## 3. Chemical Synaptic Transmission
When an action potential arrives at the axon terminal, voltage-gated Ca²⁺ channels open. Inward Ca²⁺ influx triggers SNARE-mediated exocytosis of neurotransmitter vesicles into the synaptic cleft.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_cardiovascular",
            unitId = "unit_physiology",
            title = "Cardiac Cycle & Hemodynamics",
            summary = "Excitation-contraction coupling, cardiac output regulation, and the Frank-Starling mechanism.",
            estimatedMinutes = 13,
            orderIndex = 2,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Cardiac Output", "Frank-Starling Law", "SA Node", "Action Potential", "Baroreceptor"),
            gradeLevel = GradeLevel.CLASS_11,
            markdownContent = """
# Cardiac Cycle & Hemodynamics
*Sourced from OpenStax K-12 Science & LibreTexts General Biology*

## 1. Electrophysiology of the Sinoatrial Node
The sinoatrial (SA) node acts as the intrinsic pacemaker of the mammalian heart:
- **Funny Currents (I_f):** Hyperpolarization-activated cyclic nucleotide-gated (HCN) channels permit inward Na⁺ influx, generating a slow spontaneous pacemaker potential.
- Once threshold is reached, L-type Ca²⁺ channels open, firing the cardiac action potential across both atria.

---

## 2. Hemodynamic Equations
- **Cardiac Output (CO):**
  CO = Heart Rate (HR) × Stroke Volume (SV)
- **Mean Arterial Pressure (MAP):**
  MAP ≈ CO × Total Peripheral Resistance (TPR)
- **Frank-Starling Mechanism:** Greater end-diastolic volume (EDV / preload) stretches cardiomyocytes toward optimal sarcomere length, increasing contractile force and stroke volume.
            """.trimIndent()
        ),

        // ==========================================
        // CLASS 12 / COLLEGE PREP CHAPTERS
        // ==========================================
        BiologyChapter(
            id = "ch_dna_replication",
            unitId = "unit_genetics",
            title = "DNA Architecture & Replication Mechanics",
            summary = "Antiparallel double helix structure, DNA polymerases, Okazaki fragments, and telomeric maintenance.",
            estimatedMinutes = 13,
            orderIndex = 1,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Antiparallel Double Helix", "DNA Polymerase III", "Okazaki Fragments", "Helicase", "Telomerase"),
            gradeLevel = GradeLevel.CLASS_12,
            markdownContent = """
# DNA Architecture & Replication Mechanics
*Sourced from OpenStax K-12 Science & LibreTexts General Biology*

## 1. The Watson-Crick B-DNA Model
DNA consists of two antiparallel polydeoxyribonucleotide chains wound into a right-handed double helix:
- **Sugar-Phosphate Backbone:** Phosphodiester bonds link the 3'-OH group of one deoxyribose to the 5'-phosphate of the next.
- **Complementary Base Pairing:** Adenine pairs with Thymine via 2 hydrogen bonds; Guanine pairs with Cytosine via 3 hydrogen bonds.

---

## 2. The Replication Machine
Replication is semiconservative:
- **DnaA / Origin Recognition:** Binds origin sites (oriC) and recruits helicase to unwind DNA.
- **DNA Helicase:** Unwinds the duplex ahead of the replication fork, while single-stranded binding proteins (SSB) prevent reannealing.
- **Topoisomerase (Gyrase):** Relieves positive supercoiling ahead of the fork.
- **DNA Polymerase III:** Synthesizes the leading strand continuously (5' to 3') and lagging strand discontinuously via Okazaki fragments.
- **DNA Ligase:** Seals phosphodiester nicks between adjacent fragments.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_mendelian_genetics",
            unitId = "unit_genetics",
            title = "Mendelian Genetics & Chromosomal Linkage",
            summary = "Chromosomal basis of inheritance, sex linkage, non-Mendelian epistasis, and genetic mapping.",
            estimatedMinutes = 13,
            orderIndex = 2,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Segregation", "Independent Assortment", "Epistasis", "Genetic Linkage", "Crossing Over"),
            gradeLevel = GradeLevel.CLASS_12,
            markdownContent = """
# Mendelian Genetics & Chromosomal Linkage
*Sourced from OpenStax K-12 Science & LibreTexts General Biology*

## 1. Chromosomal Basis of Inheritance
Genes are linear loci situated along homologous chromosomes. Recombination during prophase I of meiosis generates new allele combinations through crossing-over.

---

## 2. Genetic Linkage & Recombination Frequency
Genes residing physically close on the same chromosome do not assort independently:
Recombination Frequency = (Recombinant Offspring / Total Offspring) × 100%
1% recombination frequency equals 1 map unit (centiMorgan, cM).
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_biotechnology",
            unitId = "unit_biotechnology",
            title = "Recombinant DNA & Molecular Toolkits",
            summary = "Restriction endonucleases, PCR thermocycling, recombinant plasmids, and CRISPR-Cas9 endonuclease editing.",
            estimatedMinutes = 14,
            orderIndex = 1,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Restriction Enzymes", "Plasmids", "PCR", "Gel Electrophoresis", "CRISPR-Cas9"),
            gradeLevel = GradeLevel.CLASS_12,
            markdownContent = """
# Recombinant DNA & Molecular Toolkits
*Sourced from OpenStax K-12 Science & LibreTexts General Biology*

## 1. Recombinant DNA Technology
- **Restriction Endonucleases:** Bacterial enzymes (e.g., EcoRI, HindIII) cleaving specific palindromic recognition sequences, generating cohesive sticky ends.
- **Cloning Vectors:** Plasmids carrying an origin of replication, selectable antibiotic marker (e.g., ampicillin resistance), and multiple cloning sites (MCS).
- **DNA Ligase:** Joins insert DNA and digested vector via phosphodiester linkages.

---

## 2. Polymerase Chain Reaction (PCR)
Three sequential thermal phases amplify target DNA sequences exponentially:
1. **Denaturation (94–96°C):** Breaks hydrogen bonds between complementary strands.
2. **Annealing (50–65°C):** Sequence-specific synthetic oligonucleotide primers bind target loci.
3. **Extension (72°C):** Thermostable Taq polymerase synthesizes new complementary strands.

---

## 3. CRISPR-Cas9 Gene Editing
Derived from bacterial adaptive immune systems against bacteriophages, the Cas9 endonuclease is guided by a chimeric single-guide RNA (sgRNA) to create double-strand breaks at specific genomic loci.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_natural_selection",
            unitId = "unit_evolution",
            title = "Microevolution & Population Genetics",
            summary = "Hardy-Weinberg equilibrium, genetic drift, bottleneck effects, and directional, stabilizing, and disruptive selection.",
            estimatedMinutes = 13,
            orderIndex = 1,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Hardy-Weinberg", "Genetic Drift", "Bottleneck Effect", "Founder Effect", "Speciation"),
            gradeLevel = GradeLevel.CLASS_12,
            markdownContent = """
# Microevolution & Population Genetics
*Sourced from OpenStax K-12 Science & LibreTexts General Biology*

## 1. The Hardy-Weinberg Principle
In a non-evolving population, allele and genotype frequencies remain constant across generations under five assumptions:
1. No mutations.
2. Random mating.
3. No natural selection.
4. Extremely large population size (no genetic drift).
5. No gene flow (no immigration/emigration).

Equations:
p + q = 1
p² + 2pq + q² = 1
Where p = dominant allele frequency, q = recessive allele frequency.

---

## 2. Evolutionary Mechanisms
- **Natural Selection:** Directional, stabilizing, or disruptive selection altering allele frequencies based on differential reproductive fitness.
- **Genetic Drift:** Stochastic allele frequency fluctuations occurring in small populations via bottleneck effects or founder effects.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_ecosystems",
            unitId = "unit_evolution",
            title = "Biogeochemical Cycles & Ecosystem Energetics",
            summary = "Trophic energy transfer efficiencies, nitrogen fixation, carbon cycling, and global biome dynamics.",
            estimatedMinutes = 12,
            orderIndex = 2,
            sourceUrl = "https://openstax.org/k12/science",
            keyTerms = listOf("Trophic Levels", "10% Energy Rule", "Nitrogen Fixation", "Carbon Cycle", "Eutrophication"),
            gradeLevel = GradeLevel.CLASS_12,
            markdownContent = """
# Biogeochemical Cycles & Ecosystem Energetics
*Sourced from OpenStax K-12 Science & LibreTexts General Biology*

## 1. Trophic Dynamics & Energy Pyramids
Energy enters ecosystems as solar radiation and flows unidirectionally through trophic tiers:
Primary Producers → Primary Consumers (Herbivores) → Secondary Consumers → Tertiary Predators

- **Lindeman's 10% Efficiency Rule:** Only ~10% of energy at any trophic level is converted into biomass at the next level; ~90% is dissipated as metabolic heat and respiration.

---

## 2. The Nitrogen Cycle
Atmospheric N₂ is inert and unusable by plants until fixed into bioavailable ammonium and nitrate:
1. **Biological Fixation:** *Rhizobium* symbioses in legume root nodules and free-living *Azotobacter* fix N₂ into NH₃/NH₄⁺.
2. **Nitrification:** *Nitrosomonas* oxidize ammonium to nitrite (NO₂⁻); *Nitrobacter* oxidize nitrite to nitrate (NO₃⁻).
3. **Denitrification:** *Pseudomonas* reduce nitrate back to atmospheric N₂ under anaerobic soil conditions.
            """.trimIndent()
        )
    )

    val questions: List<BiologyQuestion> = listOf(
        // CLASS 9 QUESTIONS
        BiologyQuestion(
            id = "q_c9_1",
            unitId = "unit_c9_cells",
            chapterId = "ch_c9_cell_theory",
            prompt = "Which of the following cellular features is shared by BOTH prokaryotic and eukaryotic cells?",
            options = listOf(
                "Membrane-bound nucleolus",
                "Ribosomes for protein translation",
                "80S cytosolic ribosomes",
                "Endoplasmic reticulum cisternae"
            ),
            correctIndex = 1,
            explanation = "Both prokaryotes and eukaryotes possess ribosomes, genetic material (DNA), cytoplasm, and a plasma membrane. Prokaryotes utilize 70S ribosomes while eukaryotes contain 80S ribosomes, but both depend on ribosomes for translation.",
            difficulty = "Easy"
        ),
        BiologyQuestion(
            id = "q_c9_2",
            unitId = "unit_c9_cells",
            chapterId = "ch_c9_organelles",
            prompt = "Which organelle is responsible for synthesizing adenosine triphosphate (ATP) during aerobic cellular respiration?",
            options = listOf(
                "Rough Endoplasmic Reticulum",
                "Mitochondrion",
                "Golgi Apparatus",
                "Lysosome"
            ),
            correctIndex = 1,
            explanation = "Mitochondria are the powerhouses of eukaryotic cells, generating ATP via the citric acid cycle and oxidative phosphorylation.",
            difficulty = "Easy"
        ),
        BiologyQuestion(
            id = "q_c9_3",
            unitId = "unit_c9_tissues",
            chapterId = "ch_c9_plant_tissues",
            prompt = "Which plant tissue type consists of dead, heavily lignified cells that provide rigid mechanical strength?",
            options = listOf(
                "Parenchyma",
                "Collenchyma",
                "Sclerenchyma",
                "Chlorenchyma"
            ),
            correctIndex = 2,
            explanation = "Sclerenchyma tissues (fibers and sclereids) have thickened secondary walls impregnated with lignin and are dead at functional maturity, providing rigid structural support.",
            difficulty = "Medium"
        ),
        BiologyQuestion(
            id = "q_c9_4",
            unitId = "unit_c9_diversity",
            chapterId = "ch_c9_classification",
            prompt = "In Whittaker's Five Kingdom classification, unicellular eukaryotic organisms like Amoeba and Paramecium belong to which kingdom?",
            options = listOf(
                "Monera",
                "Protista",
                "Fungi",
                "Plantae"
            ),
            correctIndex = 1,
            explanation = "Kingdom Protista includes all unicellular eukaryotic microorganisms such as Amoeba, Paramecium, and Euglena.",
            difficulty = "Easy"
        ),

        // CLASS 10 QUESTIONS
        BiologyQuestion(
            id = "q_c10_1",
            unitId = "unit_c10_life_processes",
            chapterId = "ch_c10_nutrition_respiration",
            prompt = "In the human digestive system, which enzyme initiates starch breakdown in the mouth?",
            options = listOf(
                "Pepsin",
                "Salivary Amylase (Ptyalin)",
                "Trypsin",
                "Gastric Lipase"
            ),
            correctIndex = 1,
            explanation = "Salivary amylase (ptyalin) in the oral cavity initiates the chemical breakdown of dietary starch into simpler disaccharide maltose.",
            difficulty = "Easy"
        ),
        BiologyQuestion(
            id = "q_c10_2",
            unitId = "unit_c10_life_processes",
            chapterId = "ch_c10_transport_excretion",
            prompt = "What is the primary structural and functional filtration unit of the human kidney?",
            options = listOf(
                "Nephron",
                "Alveolus",
                "Neuron",
                "Glomerular Capsule"
            ),
            correctIndex = 0,
            explanation = "The nephron is the microscopic filtration unit of the kidney, carrying out ultrafiltration, selective tubular reabsorption, and secretion.",
            difficulty = "Easy"
        ),
        BiologyQuestion(
            id = "q_c10_3",
            unitId = "unit_c10_control_resources",
            chapterId = "ch_c10_nervous_reflex",
            prompt = "Which plant phytohormone promotes cell elongation and phototropic curvature toward light?",
            options = listOf(
                "Auxin",
                "Abscisic Acid",
                "Ethylene",
                "Cytokinin"
            ),
            correctIndex = 0,
            explanation = "Auxin concentrates on the shaded side of growing plant shoot tips, stimulating differential cell elongation that bends the shoot toward light (phototropism).",
            difficulty = "Medium"
        ),
        BiologyQuestion(
            id = "q_c10_4",
            unitId = "unit_c10_heredity",
            chapterId = "ch_c10_heredity_rules",
            prompt = "In a cross between two heterozygous pea plants (Tt × Tt), what is the expected phenotypic ratio of tall to dwarf offspring?",
            options = listOf(
                "1:1",
                "3:1",
                "9:3:3:1",
                "1:2:1"
            ),
            correctIndex = 1,
            explanation = "A monohybrid cross between two heterozygotes yields genotypes 1 TT : 2 Tt : 1 tt, resulting in a 3:1 phenotypic ratio (3 tall : 1 dwarf).",
            difficulty = "Easy"
        ),

        // CLASS 11 / AP BIOLOGY QUESTIONS
        BiologyQuestion(
            id = "q_cell_3",
            unitId = "unit_cells",
            chapterId = "ch_membrane_transport",
            prompt = "The sodium-potassium pump (Na+/K+-ATPase) operates through which stoichiometry and energetic mechanism per cycle of ATP hydrolysis?",
            options = listOf(
                "Exports 3 Na+ ions, imports 2 K+ ions via primary active transport",
                "Imports 3 Na+ ions, exports 2 K+ ions via facilitated diffusion",
                "Exports 2 Na+ ions, imports 3 K+ ions via secondary active transport",
                "Transports equal ratios of 1 Na+ to 1 K+ down concentration gradients"
            ),
            correctIndex = 0,
            explanation = "The electrogenic Na+/K+-ATPase hydrolyzes 1 ATP molecule to export 3 Na+ ions out of the cell while importing 2 K+ ions into the cytosol, creating negative resting potential and the sodium gradient utilized by secondary active transporters.",
            difficulty = "Medium"
        ),
        BiologyQuestion(
            id = "q_cell_5",
            unitId = "unit_cells",
            chapterId = "ch_cellular_respiration",
            prompt = "During aerobic respiration, what is the immediate energetic driver powering the rotation of the catalytic F1 headpiece in ATP synthase?",
            options = listOf(
                "Direct transfer of high-energy electrons from cytochrome c",
                "The proton-motive force dissipating as H+ ions flux through the F0 rotor subunit",
                "Hydrolysis of GTP in the mitochondrial matrix",
                "Oxidation of succinate to fumarate in Complex II"
            ),
            correctIndex = 1,
            explanation = "The electron transport chain pumps protons into the mitochondrial intermembrane space. The resulting proton-motive force drives protons through the membrane-spanning F0 rotor of ATP synthase, causing mechanical rotation that drives ATP synthesis in the F1 subunit.",
            difficulty = "Hard"
        ),
        BiologyQuestion(
            id = "q_bot_1",
            unitId = "unit_botany",
            chapterId = "ch_plant_tissues",
            prompt = "According to the Cohesion-Tension theory, what provides the fundamental driving pulling force for the upward ascent of sap in xylem vessels?",
            options = listOf(
                "Positive hydrostatic root pressure squeezing water upward from cortex cells",
                "Transpirational evaporation of water vapor through leaf stomata creating negative tension",
                "Active ATP-driven peristaltic contractions in tracheid wall fibers",
                "Capillary forces acting alone in microscopic root hairs"
            ),
            correctIndex = 1,
            explanation = "Solar-driven evaporation (transpiration) from mesophyll cell surfaces through stomata creates microscopic surface tension and negative water potential (tension). This pulls the continuous cohesive water column upward through xylem conduits.",
            difficulty = "Medium"
        ),
        BiologyQuestion(
            id = "q_phys_1",
            unitId = "unit_physiology",
            chapterId = "ch_neurobiology",
            prompt = "During the repolarization phase of a neuronal action potential, which channel state transition primarily restores the negative membrane potential?",
            options = listOf(
                "Opening of voltage-gated Na+ channels and closing of Cl- channels",
                "Inactivation of voltage-gated Na+ channels and opening of voltage-gated K+ channels",
                "Activation of the Na+/K+ ATPase to pump 3 K+ in and 2 Na+ out",
                "Opening of presynaptic voltage-gated Ca2+ channels"
            ),
            correctIndex = 1,
            explanation = "Repolarization occurs when the inactivation gates of voltage-gated Na+ channels close (terminating depolarizing influx) while delayed-rectifier voltage-gated K+ channels open, permitting rapid outward K+ efflux down its electrochemical gradient.",
            difficulty = "Medium"
        ),

        // CLASS 12 / COLLEGE PREP QUESTIONS
        BiologyQuestion(
            id = "q_gen_1",
            unitId = "unit_genetics",
            chapterId = "ch_dna_replication",
            prompt = "Why does DNA replication require the continuous synthesis of Okazaki fragments on the lagging strand?",
            options = listOf(
                "DNA polymerases can only synthesize polynucleotide chains in the 5' to 3' direction",
                "Helicase can only unwind DNA in one direction at a time",
                "The lagging strand contains ribonucleotides rather than deoxyribonucleotides",
                "Topoisomerase blocks continuous polymerase motion on the lagging strand"
            ),
            correctIndex = 0,
            explanation = "Because DNA polymerases exclusively add incoming dNTPs to the free 3'-OH group of an existing strand (synthesizing 5' to 3'), the antiparallel parental lagging strand (oriented 5' to 3' toward the fork) must be replicated discontinuously away from the fork.",
            difficulty = "Medium"
        ),
        BiologyQuestion(
            id = "q_gen_2",
            unitId = "unit_genetics",
            chapterId = "ch_dna_replication",
            prompt = "Which enzyme catalyzes the relief of positive supercoiling and torsional tension ahead of the advancing replication fork?",
            options = listOf(
                "DNA Ligase",
                "Topoisomerase (Gyrase)",
                "Primase",
                "Single-Stranded DNA-Binding Protein (SSB)"
            ),
            correctIndex = 1,
            explanation = "As helicase unwinds double-stranded DNA, torsional stress builds up ahead of the replication fork. Topoisomerases relieve this supercoiling by cleaving phosphodiester backbones, allowing rotation or unknotting, and then resealing the strands.",
            difficulty = "Easy"
        ),
        BiologyQuestion(
            id = "q_bio_1",
            unitId = "unit_biotechnology",
            chapterId = "ch_biotechnology",
            prompt = "What is the key enzymatic property of Taq polymerase that makes it indispensable for automated PCR thermocycling?",
            options = listOf(
                "High exonuclease proofreading capability at 37°C",
                "Thermostability allowing it to withstand 95°C denaturation temperatures without denaturing",
                "Ability to synthesize DNA without an oligonucleotide primer",
                "Capacity to join blunt DNA ends without DNA ligase"
            ),
            correctIndex = 1,
            explanation = "Isolated from the thermophilic bacterium Thermus aquaticus, Taq polymerase is heat-stable and retains enzymatic activity even after repeated thermal denaturation cycles at 95°C.",
            difficulty = "Easy"
        ),
        BiologyQuestion(
            id = "q_evo_1",
            unitId = "unit_evolution",
            chapterId = "ch_natural_selection",
            prompt = "In a population in Hardy-Weinberg equilibrium, if 16% of individuals express a recessive phenotype (aa), what is the frequency of heterozygous carriers (Aa)?",
            options = listOf(
                "0.16 (16%)",
                "0.48 (48%)",
                "0.36 (36%)",
                "0.24 (24%)"
            ),
            correctIndex = 1,
            explanation = "Given q² = 0.16, q = sqrt(0.16) = 0.4. Because p + q = 1, p = 0.6. The frequency of heterozygous carriers is 2pq = 2 × (0.6) × (0.4) = 0.48 or 48%.",
            difficulty = "Medium"
        )
    )
}
