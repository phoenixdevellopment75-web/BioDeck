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
        BiologyUnit(
            id = "unit_cells",
            title = "Cellular Biology & Biochemistry",
            subtitle = "Molecular Machinery & Energy",
            description = "Explore cellular architecture, macromolecular biochemistry, membrane transport, and bioenergetic pathways sourced from bio.libretexts.org.",
            orderIndex = 1,
            colorHex = 0xFF4C662BL, // Sage green
            shape = TopicShape.FLOWER,
            iconKey = "cell"
        ),
        BiologyUnit(
            id = "unit_genetics",
            title = "Genetics & Molecular Biology",
            subtitle = "Heredity, DNA & Expression",
            description = "Master DNA replication, transcription, translational kinetics, Mendelian heredity, and modern biotechnology.",
            orderIndex = 2,
            colorHex = 0xFF3F5F90L, // Slate blue
            shape = TopicShape.COOKIE_7_SIDED,
            iconKey = "dna"
        ),
        BiologyUnit(
            id = "unit_evolution",
            title = "Evolution & Ecosystems",
            subtitle = "Speciation & Ecology",
            description = "Investigate natural selection, population genetics, phylogenetic cladistics, and ecosystem biogeochemical cycles.",
            orderIndex = 3,
            colorHex = 0xFF7D5260L, // Warm rose
            shape = TopicShape.CLOVER_4_LEAF,
            iconKey = "tree"
        ),
        BiologyUnit(
            id = "unit_botany",
            title = "Botany & Plant Physiology",
            subtitle = "Plant Tissues & Transpiration",
            description = "Examine plant anatomy, vascular transport, photosynthesis adaptations, phytohormones, and angiosperm reproduction.",
            orderIndex = 4,
            colorHex = 0xFF2E6B4DL, // Deep forest green
            shape = TopicShape.SUNNY,
            iconKey = "leaf"
        ),
        BiologyUnit(
            id = "unit_physiology",
            title = "Animal & Human Physiology",
            subtitle = "Organ Systems & Homeostasis",
            description = "Analyze neurobiology, cardiovascular dynamics, renal osmoregulation, endocrine signaling, and immunological defenses.",
            orderIndex = 5,
            colorHex = 0xFF9E4731L, // Terracotta / rust
            shape = TopicShape.HEART,
            iconKey = "heart"
        )
    )

    val chapters: List<BiologyChapter> = listOf(
        // UNIT 1: CELLS
        BiologyChapter(
            id = "ch_cell_structure",
            unitId = "unit_cells",
            title = "Cell Structure & Organelle Dynamics",
            summary = "Comparative analysis of prokaryotic vs eukaryotic cytology and the endomembrane system.",
            estimatedMinutes = 12,
            orderIndex = 1,
            sourceUrl = "https://bio.libretexts.org/Bookshelves/Introductory_and_General_Biology/Book%3A_General_Biology_(Boundless)/04%3A_Cell_Structure",
            keyTerms = listOf("Endomembrane System", "Mitochondria", "Ribosomes", "Cytoskeleton", "Lysosomes"),
            markdownContent = """
# Cell Structure & Organelle Dynamics
*Sourced and adapted from bio.libretexts.org General Biology (Boundless)*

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
- **Smooth Endoplasmic Reticulum (SER):** Lacks ribosomes; catalyzes lipid and steroid synthesis, carbohydrate metabolism, and hepatic detoxification of xenobiotics, while serving as the primary calcium sink in sarcoplasmic reticulum.
- **Golgi Apparatus:** Possesses a polarized structure with *cis*-cisternae (entry face receiving vesicular cargo from ER), medial cisternae (glycosylation and remodeling), and *trans*-cisternae (sorting hub producing clathrin- and COP-coated secretory vesicles).
- **Lysosomes & Peroxisomes:** Lysosomes maintain an acidic luminal pH (~4.5–5.0) via vacuolar H+-ATPases, housing acid hydrolases for autophagy and phagocytosis. Peroxisomes carry out beta-oxidation of very-long-chain fatty acids and quench reactive peroxide via catalase.

---

## 3. Bioenergetic Organelles & Endosymbiosis
Both **mitochondria** and **chloroplasts** arose through ancient primary endosymbiosis:
- **Mitochondria:** Enclosed by an outer membrane with porins and an inner membrane deeply folded into cristae to maximize surface area for oxidative phosphorylation complexes I–V.
- **Chloroplasts:** Possess thylakoid discs stacked into grana suspended within the stroma, housing photosystems I and II and RuBisCO.
- **Endosymbiotic Evidence:** Both organelles retain circular closed-loop DNA genomes, replicate independently via binary fission, and utilize 70S prokaryotic-like ribosomes sensitive to chloramphenicol.
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_membrane_transport",
            unitId = "unit_cells",
            title = "Membrane Transport & Cellular Signaling",
            summary = "Fluid mosaic architecture, selective permeability, ion channels, active pumps, and secondary messenger cascades.",
            estimatedMinutes = 14,
            orderIndex = 2,
            sourceUrl = "https://bio.libretexts.org/Bookshelves/Introductory_and_General_Biology/Book%3A_General_Biology_(Boundless)/05%3A_Structure_and_Function_of_Plasma_Membranes",
            keyTerms = listOf("Fluid Mosaic Model", "Na+/K+ ATPase", "Facilitated Diffusion", "Secondary Messenger", "G-Protein Coupled Receptors"),
            markdownContent = """
# Membrane Transport & Cellular Signaling
*Sourced and adapted from bio.libretexts.org General Biology*

## 1. The Fluid Mosaic Model
The biological membrane consists of an amphipathic phospholipid bilayer with integrated proteins and carbohydrates:
- **Lipid Dynamics:** Phospholipids undergo rapid lateral diffusion (~10^7 times/second) while transverse flip-flop is energetically rare without flippases or scramblases.
- **Cholesterol as a Fluidity Buffer:** In eukaryotic membranes, cholesterol dampens excessive membrane fluidity at high temperatures by restraining hydrocarbon chain motion, while preventing crystalline phase packing at lower temperatures.
- **Integral vs Peripheral Proteins:** Integral proteins span the hydrophobic core (typically via alpha-helical transmembrane domains), whereas peripheral proteins associate transiently via polar headgroup interactions or GPI anchors.

---

## 2. Thermodynamics of Membrane Transport
- **Passive Transport:** Movement driven down thermodynamic chemical or electrochemical gradients without ATP hydrolysis.
  - *Simple Diffusion:* Small nonpolar solutes (O2, CO2, steroid hormones).
  - *Facilitated Diffusion:* Hydrophilic solutes passing through stereospecific uniporters (e.g., GLUT1) or gated ion channels (voltage-, ligand-, or mechanically-gated).
  - *Osmosis:* Bulk water flux across selectively permeable boundaries mediated by aquaporins.
- **Active Transport:**
  - *Primary Active Transport:* Directly couples ATP cleavage to endergonic transport against gradients. Archetype: **Na+/K+-ATPase** pumps 3 Na+ out and 2 K+ in per ATP, establishing negative resting membrane potentials and osmotic stability.
  - *Secondary Active Transport (Cotransport):* Utilizes the electrochemical potential energy stored in an established primary gradient (e.g., Na+/glucose symporter SGLT1 in enterocytes).

---

## 3. Signal Transduction Mechanisms
Cells perceive extracellular ligands through cell-surface receptors:
1. **G-Protein Coupled Receptors (GPCRs):** 7-transmembrane domain receptors that activate heterotrimeric G-proteins (Gs, Gi, Gq). Gs stimulates adenylyl cyclase, escalating intracellular cyclic AMP (cAMP) and activating Protein Kinase A (PKA).
2. **Receptor Tyrosine Kinases (RTKs):** Ligand binding drives dimerization, autophosphorylation of cytoplasmic tyrosine residues, and recruitment of SH2-domain adaptors (e.g., Grb2-SOS triggering the Ras-Raf-MEK-ERK MAPK cascade).
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_cellular_respiration",
            unitId = "unit_cells",
            title = "Cellular Respiration & Bioenergetics",
            summary = "Step-by-step breakdown of glycolysis, pyruvate oxidation, the citric acid cycle, and chemiosmotic oxidative phosphorylation.",
            estimatedMinutes = 15,
            orderIndex = 3,
            sourceUrl = "https://bio.libretexts.org/Bookshelves/Introductory_and_General_Biology/Book%3A_General_Biology_(Boundless)/07%3A_Cellular_Respiration",
            keyTerms = listOf("Glycolysis", "Citric Acid Cycle", "Chemiosmosis", "ATP Synthase", "Electron Transport Chain"),
            markdownContent = """
# Cellular Respiration & Bioenergetics
*Sourced from bio.libretexts.org Bioenergetics Library*

## 1. Overview of Aerobic Catabolism
Aerobic cellular respiration converts chemical potential energy from glucose into bioavailable adenosine triphosphate (ATP):
${'$'}${'$'}\text{C}_6\text{H}_{12}\text{O}_6 + 6\text{O}_2 \rightarrow 6\text{CO}_2 + 6\text{H}_2\text{O} + 30\text{--}32\text{ ATP}${'$'}${'$'}

The process occurs across four sequential stages:
1. **Glycolysis (Cytosol)**
2. **Pyruvate Decarboxylation (Mitochondrial Matrix)**
3. **Citric Acid (Krebs) Cycle (Mitochondrial Matrix)**
4. **Oxidative Phosphorylation & Chemiosmosis (Inner Mitochondrial Membrane)**

---

## 2. Metabolic Pathways
### A. Glycolysis
- **Energy Investment Phase:** 2 ATP consumed by hexokinase and phosphofructokinase-1 (PFK-1, the key allosteric rate-limiting checkpoint inhibited by ATP and citrate).
- **Energy Payoff Phase:** Produces 4 ATP (via substrate-level phosphorylation) and 2 NADH. Net yield per glucose: **2 Pyruvate + 2 ATP + 2 NADH**.

### B. Pyruvate Dehydrogenase Complex
Pyruvate translocates into the matrix via mitochondrial pyruvate carrier (MPC). The multi-enzyme Pyruvate Dehydrogenase (PDH) complex catalyzes oxidative decarboxylation, releasing 1 CO2 and reducing 1 NAD+ to yield **Acetyl-CoA** per pyruvate.

### C. Citric Acid Cycle
Acetyl-CoA (2C) condenses with Oxaloacetate (4C) to generate Citrate (6C). Through two successive decarboxylations:
- 1 Turn yields: 3 NADH, 1 FADH2, 1 GTP (or ATP), and 2 CO2.
- Per starting glucose molecule (2 turns): **6 NADH + 2 FADH2 + 2 GTP + 4 CO2**.

---

## 3. Chemiosmosis & The Electron Transport Chain
Electrons from NADH and FADH2 feed into complexes I–IV:
- **Complex I (NADH:ubiquinone oxidoreductase):** Pumps 4 H+ across inner membrane.
- **Complex II (Succinate dehydrogenase):** Transfers electrons to ubiquinone without proton translocation.
- **Complex III (Cytochrome bc1 complex):** Pumps 4 H+ via the Q-cycle.
- **Complex IV (Cytochrome c oxidase):** Translocates 2 H+ and reduces terminal O2 to H2O.
- **ATP Synthase (Complex V):** Protons flux back down the proton-motive force through the F0 rotor, driving conformational rotation in the F1 catalytic headpiece to synthesize ~1 ATP per 3–4 H+.
            """.trimIndent()
        ),
        // UNIT 2: GENETICS
        BiologyChapter(
            id = "ch_dna_replication",
            unitId = "unit_genetics",
            title = "DNA Architecture & High-Fidelity Replication",
            summary = "Antiparallel double helix structure, leading and lagging strand synthesis, Okazaki fragments, and proofreading.",
            estimatedMinutes = 14,
            orderIndex = 1,
            sourceUrl = "https://bio.libretexts.org/Bookshelves/Introductory_and_General_Biology/Book%3A_General_Biology_(Boundless)/14%3A_DNA_Structure_and_Function",
            keyTerms = listOf("DNA Polymerase III", "Helicase", "Okazaki Fragments", "Telomerase", "Topoisomerase"),
            markdownContent = """
# DNA Architecture & High-Fidelity Replication
*Sourced and adapted from bio.libretexts.org Molecular Genetics*

## 1. Double Helix Molecular Geometry
DNA consists of two polynucleotide strands wound in an antiparallel, right-handed double helix (B-DNA):
- **Backbone:** Alternating deoxyribose sugars and phosphodiester bonds linking 3'-hydroxyl and 5'-phosphate moieties.
- **Watson-Crick Base Pairing:** Adenine pairs with Thymine via 2 hydrogen bonds; Guanine pairs with Cytosine via 3 hydrogen bonds. This imparts greater thermal and chemical stability to GC-rich regions.
- **Dimensions:** 10.5 base pairs per helical turn (3.4 nm pitch), generating distinct major and minor grooves crucial for sequence-specific transcription factor binding.

---

## 2. Replication Fork Machinery
DNA replication is **semiconservative** and **bidirectional**, initiating at defined origins of replication (*ori*):
- **DnaA / ORC:** Recognizes consensus origin sequences and recruits the replisome.
- **DNA Helicase (DnaB / MCM):** Hydrolyzes ATP to unwind the parental duplex, generating replication forks.
- **Topoisomerase (Gyrase):** Relieves downstream positive supercoiling and torsional strain by introducing transient single- or double-strand breaks.
- **Single-Stranded Binding Proteins (SSB / RPA):** Prevent single strands from reannealing or forming secondary hairpin loops.
- **Primase (DnaG / Pol alpha-primase):** Synthesizes short 10–12 nt RNA primers requisite for polymerases lacking *de novo* initiation capability.

---

## 3. Asymmetric Fork Kinetics & Proofreading
- **Leading Strand:** Synthesized continuously in the 5' to 3' direction toward the advancing replication fork by DNA Polymerase III (in bacteria) or Pol epsilon (in eukaryotes).
- **Lagging Strand:** Synthesized discontinuously away from the fork as discrete **Okazaki fragments** (100–200 nt in eukaryotes, 1000–2000 nt in prokaryotes) by Pol delta.
- **Primer Removal & Ligation:** RNA primers are excised (Pol I in bacteria, RNase H/FEN1 in eukaryotes), gaps filled with dNTPs, and remaining nicks sealed by **DNA Ligase** utilizing ATP or NAD+.
- **Fidelity & Proofreading:** Replicative polymerases possess intrinsic 3' to 5' exonuclease proofreading activity, decreasing replication error rates from 10^-5 to 10^-7, further reduced to 10^-9 by post-replicative mismatch repair (MMR).
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_gene_expression",
            unitId = "unit_genetics",
            title = "Transcription, Translation & The Genetic Code",
            summary = "RNA polymerase mechanics, pre-mRNA splicing, 5' capping, polyadenylation, tRNA charging, and ribosomal translation stages.",
            estimatedMinutes = 16,
            orderIndex = 2,
            sourceUrl = "https://bio.libretexts.org/Bookshelves/Introductory_and_General_Biology/Book%3A_General_Biology_(Boundless)/15%3A_Genes_and_Proteins",
            keyTerms = listOf("RNA Polymerase II", "Spliceosome", "Codon", "Aminoacyl-tRNA", "Ribosome"),
            markdownContent = """
# Transcription, Translation & The Genetic Code
*Sourced from bio.libretexts.org Molecular Biology*

## 1. Transcription in Eukaryotes
Transcription is the enzyme-catalyzed synthesis of RNA from a complementary DNA template strand (3' to 5'):
- **Promoter Recognition:** TATA-binding protein (TBP) of TFIID binds the consensus TATA box ~25–30 bp upstream of the transcription start site (+1), recruiting RNA Polymerase II.
- **Elongation:** RNA Pol II synthesizes pre-mRNA 5' to 3' without requiring a primer.
- **Cotranslational Pre-mRNA Processing:**
  1. *5' 7-methylguanosine Cap:* Added via 5'-to-5' triphosphate linkage; protects against exonucleolytic degradation and serves as the eIF4E binding site for translation initiation.
  2. *Spliceosome Assembly:* Small nuclear ribonucleoproteins (snRNPs U1, U2, U4, U5, U6) recognize 5' splice donor (GU), branch point adenine, and 3' splice acceptor (AG) sites to excise introns via two transesterification steps forming a lariat intermediate.
  3. *3' Cleavage & Polyadenylation:* Polyadenylate polymerase adds 150–250 adenine residues following the AAUAAA consensus signal, enhancing nuclear export and translational efficiency.

---

## 2. Translation & Ribosomal Kinetics
Translation decodes the triplet genetic code into polypeptides:
- **Degeneracy & Wobble Hypothesis:** 64 codons encode 20 standard amino acids and 3 stop signals (UAA, UAG, UGA). Wobble base pairing at the 3rd codon base (5' position on anticodon) accommodates non-standard Watson-Crick pairing (e.g., inosine pairing with A, U, or C).
- **tRNA Charging:** Aminoacyl-tRNA synthetases couple specific amino acids to their cognate tRNAs in an ATP-dependent two-step reaction with proofreading editing pockets.
- **Ribosome Sites:**
  - **A (Aminoacyl) Site:** Accepts incoming charged aminoacyl-tRNA.
  - **P (Peptidyl) Site:** Holds the tRNA tethered to the nascent growing polypeptide chain.
  - **E (Exit) Site:** Discharges deacylated tRNAs.
- **Peptide Bond Formation:** Catalyzed by the 28S/23S rRNA **peptidyl transferase** ribozyme center within the large ribosomal subunit.
            """.trimIndent()
        ),
        // UNIT 3: EVOLUTION & ECOLOGY
        BiologyChapter(
            id = "ch_natural_selection",
            unitId = "unit_evolution",
            title = "Mechanisms of Evolution & Population Genetics",
            summary = "Natural selection modes, genetic drift, gene flow, mutation, and mathematical Hardy-Weinberg equilibrium principles.",
            estimatedMinutes = 13,
            orderIndex = 1,
            sourceUrl = "https://bio.libretexts.org/Bookshelves/Introductory_and_General_Biology/Book%3A_General_Biology_(Boundless)/19%3A_The_Evolution_of_Populations",
            keyTerms = listOf("Hardy-Weinberg", "Genetic Drift", "Directional Selection", "Bottleneck Effect", "Speciation"),
            markdownContent = """
# Mechanisms of Evolution & Population Genetics
*Sourced from bio.libretexts.org Evolution & Population Biology*

## 1. Evolution as Allele Frequency Shifts
Biological evolution is formally defined as changes in allele frequencies within a breeding population over generational time. Microevolutionary changes stem from five fundamental forces:
1. **Natural Selection:** Non-random differential reproductive success based on heritable phenotypic variation.
2. **Genetic Drift:** Stochastic fluctuations in allele frequencies that disproportionately impact small demes (e.g., Founder Effect, Population Bottleneck).
3. **Gene Flow (Migration):** Transfer of genetic variants between distinct populations, homogenizing allele frequencies and counteracting divergent adaptation.
4. **Mutation:** The sole novel source of new alleles, providing raw variation.
5. **Non-Random Mating:** Assortative mating or inbreeding shifts genotype frequencies toward homozygosity without altering underlying allele frequencies.

---

## 2. Hardy-Weinberg Equilibrium Principle
In an idealized, non-evolving diploid population, allele and genotype frequencies remain constant across generations:
${'$'}${'$'}p + q = 1${'$'}${'$'}
${'$'}${'$'}p^2 + 2pq + q^2 = 1${'$'}${'$'}

Where:
- ${'$'}p${'$'} = frequency of dominant allele ${'$'}A${'$'}
- ${'$'}q${'$'} = frequency of recessive allele ${'$'}a${'$'}
- ${'$'}p^2${'$'} = frequency of homozygous dominant genotype ${'$'}AA${'$'}
- ${'$'}2pq${'$'} = frequency of heterozygous genotype ${'$'}Aa${'$'}
- ${'$'}q^2${'$'} = frequency of homozygous recessive genotype ${'$'}aa${'$'}

### Assumptions of Hardy-Weinberg:
- Infinitely large population size (negligible genetic drift).
- Complete panmixia (random mating).
- Absence of selective pressures on the locus.
- Zero gene flow (closed population).
- No net mutation rate.

---

## 3. Modes of Natural Selection
- **Directional Selection:** Favors one phenotypic extreme, shifting the population mean (e.g., antibiotic resistance evolution in pathogenic bacteria).
- **Stabilizing Selection:** Favors intermediate phenotypes, pruning extremes and reducing phenotypic variance (e.g., human infant birth weight).
- **Disruptive (Diversifying) Selection:** Favors both phenotypic extremes over intermediate forms, potentially driving sympatric speciation (e.g., seedcracker bill sizes in environments with only small and large seeds).
            """.trimIndent()
        ),
        // UNIT 4: BOTANY
        BiologyChapter(
            id = "ch_plant_physiology",
            unitId = "unit_botany",
            title = "Plant Tissues, Transport & Transpiration",
            summary = "Xylem and phloem architecture, cohesion-tension theory, stomatal biomechanics, and pressure-flow hypothesis.",
            estimatedMinutes = 14,
            orderIndex = 1,
            sourceUrl = "https://bio.libretexts.org/Bookshelves/Botany/Botany_(Ha_Morrow_and_Algiers)/04%3A_Plant_Physiology_and_Regulation",
            keyTerms = listOf("Cohesion-Tension Theory", "Xylem Tracheids", "Phloem Sieve Tubes", "Stomata", "Pressure-Flow Hypothesis"),
            markdownContent = """
# Plant Tissues, Transport & Transpiration
*Sourced from bio.libretexts.org Botany & Plant Physiology*

## 1. Plant Tissue Architecture
Plant bodies are organized into three primary tissue systems derived from apical and lateral meristems:
- **Dermal Tissue:** Cutinized epidermis, trichomes, and guard cells governing gas exchange and water retention.
- **Ground Tissue:** Parenchyma (metabolic, photosynthetic, and storage cells), Collenchyma (flexible tensile support in growing shoots), and Sclerenchyma (lignified dead sclereids and fibers providing rigid compressive support).
- **Vascular Tissue:** Long-distance conductive conduits:
  - *Xylem:* Comprises dead-at-maturity **tracheids** and **vessel elements** reinforced with secondary lignified cell walls for negative-pressure water transport.
  - *Phloem:* Comprises living **sieve-tube elements** lacking nuclei and vacuolar structures, supported metabolically by adjoining nucleated **companion cells** through dense plasmodesmata.

---

## 2. Water Transport: The Cohesion-Tension Mechanism
Water ascends tall vascular plants without mechanical pumping through solar-driven transpiration:
1. **Evaporation at Stomata:** Water evaporates from mesophyll cell walls into intercellular substomatal cavities, exiting open stomata.
2. **Negative Hydrostatic Pressure (Tension):** Meniscus curvature in mesophyll microfibrils generates tensile suction (negative water potential ${'$'}\Psi_w${'$'}).
3. **Cohesion & Adhesion:** Hydrogen bonding between water molecules (**cohesion**) prevents cavitation breaks in the water column, while attraction between polar water molecules and hydrophilic xylem wall cellulose/lignin (**adhesion**) resists gravitational collapse.
4. **Soil-to-Leaf Gradient:** Water flows passively down continuous water potential gradients: ${'$'}\Psi_{\text{soil}} > \Psi_{\text{root}} > \Psi_{\text{stem}} > \Psi_{\text{leaf}} > \Psi_{\text{atmosphere}}${'$'}.

---

## 3. Phloem Translocation: The Pressure-Flow Hypothesis
Carbohydrates (primarily sucrose) translocate from **sources** (mature photosynthetic leaves or storage roots) to **sinks** (apical meristems, developing fruit):
- **Phloem Loading:** H+/sucrose symporters actively load sucrose into companion cells and sieve tubes, drastically lowering solute potential (${'$'}\Psi_s${'$'}).
- **Osmotic Influx:** Water fluxes from adjacent xylem into phloem sieve tubes, driving up turgor/pressure potential (${'$'}\Psi_p${'$'}).
- **Bulk Flow:** Hydrostatic pressure differential pushes sap toward sinks, where sugars are unloaded, triggering osmotic water return to xylem.
            """.trimIndent()
        ),
        // UNIT 5: HUMAN PHYSIOLOGY
        BiologyChapter(
            id = "ch_neurophysiology",
            unitId = "unit_physiology",
            title = "Neurophysiology, Action Potentials & Synapses",
            summary = "Resting potential thermodynamics, voltage-gated ion channels, action potential propagation, and chemical neurotransmission.",
            estimatedMinutes = 15,
            orderIndex = 1,
            sourceUrl = "https://bio.libretexts.org/Bookshelves/Anatomy_and_Physiology/Anatomy_and_Physiology_1e_(OpenStax)/Unit_3%3A_Regulation_Integration_and_Control/12%3A_The_Nervous_System_and_Nervous_Tissue",
            keyTerms = listOf("Action Potential", "Refractory Period", "Myelin Sheath", "Synapse", "Neurotransmitter"),
            markdownContent = """
# Neurophysiology, Action Potentials & Synapses
*Sourced from bio.libretexts.org Human Anatomy & Physiology*

## 1. Biophysics of the Resting Membrane Potential
Excitable neuronal membranes maintain a polarized resting potential (${'$'}V_m \approx -70\text{ mV}${'$'}):
- **Electrochemical Gradients:** Established primarily by the electrogenic **Na+/K+-ATPase** (extruding 3 Na+ for 2 K+ imported per ATP).
- **Selective Permeability:** Resting membranes feature abundant open non-gated **K+ leak channels**, allowing K+ to exit down its chemical concentration gradient until electrical repulsion balances efflux.
- **Goldman-Hodgkin-Katz (GHK) Equation:** Predicts ${'$'}V_m${'$'} based on intra- and extracellular concentrations and relative permeabilities of Na+, K+, and Cl-. Because ${'$'}P_K \gg P_{Na}${'$'}, resting ${'$'}V_m${'$'} sits close to the potassium Nernst equilibrium potential (${'$'}E_K \approx -90\text{ mV}${'$'}).

---

## 2. Phases of the Action Potential
The action potential is an all-or-none regenerative depolarizing wave triggered when membrane potential reaches threshold (${'$'}\approx -55\text{ mV}${'$'}):
1. **Depolarization:** Reaching threshold opens activation gates of **voltage-gated Na+ channels (Nav)**. Inward Na+ current accelerates rapidly via positive feedback, driving ${'$'}V_m${'$'} toward ${'$'}+30\text{ mV}${'$'}.
2. **Repolarization:** At peak voltage, Nav inactivation gates (*ball-and-chain*) close, terminating inward current. Concurrently, delayed-rectifier **voltage-gated K+ channels (Kv)** open, permitting massive K+ efflux.
3. **Hyperpolarization (Undershoot):** Sustained Kv conductance drives ${'$'}V_m${'$'} toward ${'$'}E_K${'$'} (${'$'}-80${'$'} to ${'$'}-90\text{ mV}${'$'}) before closing.
4. **Refractory Periods:**
   - *Absolute Refractory Period:* Nav channels remain inactivated; no stimulus can trigger a second spike.
   - *Relative Refractory Period:* Nav channels have transitioned to closed-rested states, but residual Kv conductance requires suprathreshold depolarization to fire.

---

## 3. Saltatory Conduction & Synaptic Transmission
- **Myelination:** Oligodendrocytes (CNS) and Schwann cells (PNS) wrap axons in lipid-rich myelin sheaths, restricting ion channels to unmyelinated **Nodes of Ranvier**. Electrotonic current jumps rapidly between nodes (**saltatory conduction**), increasing propagation velocity up to 120 m/s.
- **Chemical Synapse:**
  - Depolarization of presynaptic axon terminal triggers opening of **voltage-gated Ca2+ channels**.
  - Inward Ca2+ binds **synaptotagmin**, triggering SNARE-complex (synaptobrevin, syntaxin, SNAP-25) mediated exocytosis of neurotransmitter vesicles into the synaptic cleft.
  - Neurotransmitters bind ionotropic (ligand-gated channels) or metabotropic (GPCR) receptors on the postsynaptic membrane, generating EPSPs (e.g., glutamate opening AMPA/NMDA) or IPSPs (e.g., GABA opening Cl- channels).
            """.trimIndent()
        ),
        BiologyChapter(
            id = "ch_cardiovascular",
            unitId = "unit_physiology",
            title = "Cardiovascular Dynamics & Systemic Circulation",
            summary = "Cardiac cycle mechanics, electrical conduction network, capillary exchange, and blood pressure regulation.",
            estimatedMinutes = 14,
            orderIndex = 2,
            sourceUrl = "https://bio.libretexts.org/Bookshelves/Anatomy_and_Physiology/Anatomy_and_Physiology_1e_(OpenStax)/Unit_4%3A_Fluids_and_Transport/19%3A_The_Cardiovascular_System_-_Blood_Vessels_and_Circulation",
            keyTerms = listOf("Cardiac Output", "Sinoatrial Node", "Frank-Starling Law", "Baroreceptor Reflex", "Capillary Exchange"),
            markdownContent = """
# Cardiovascular Dynamics & Systemic Circulation
*Sourced from bio.libretexts.org Human Physiology*

## 1. The Cardiac Cycle & Electrical Conduction
The human heart functions as a dual myogenic muscular pump coordinating pulmonary and systemic circuits:
- **Pacemaker Pathway:** Action potentials originate spontaneously in the **Sinoatrial (SA) Node** (the primary pacemaker featuring hyperpolarization-activated cyclic nucleotide-gated HCN 'funny' channels). The wave sweeps across atria, pauses at the **Atrioventricular (AV) Node** (allowing ventricular filling), and propagates through the **Bundle of His**, bundle branches, and **Purkinje fibers** to trigger apex-to-base ventricular systole.
- **Ventricular Pressures:** During isovolumetric contraction, both AV and semilunar valves remain shut while ventricular tension escalates. Exceeding aortic/pulmonary pressure forces semilunar valves open, ejecting stroke volume (SV).

---

## 2. Hemodynamics & The Frank-Starling Law
- **Cardiac Output (CO):**
  ${'$'}${'$'}\text{CO} = \text{Heart Rate (HR)} \times \text{Stroke Volume (SV)}${'$'}${'$'}
- **Frank-Starling Law of the Heart:** Increased end-diastolic volume (EDV / preload) stretches cardiomyocytes closer to optimal actin-myosin sarcomere overlap, enhancing contractile force and automatically matching venous return to stroke volume.
- **Mean Arterial Pressure (MAP):**
  ${'$'}${'$'}\text{MAP} \approx \text{CO} \times \text{Total Peripheral Resistance (TPR)}${'$'}${'$'}
  Regulated acutely via the medullary **baroreceptor reflex** sensing aortic arch and carotid sinus stretch.
            """.trimIndent()
        )
    )

    val questions: List<BiologyQuestion> = listOf(
        // UNIT 1: CELL BIOLOGY
        BiologyQuestion(
            id = "q_cell_1",
            unitId = "unit_cells",
            chapterId = "ch_cell_structure",
            prompt = "Which of the following cellular features is shared by BOTH prokaryotic and eukaryotic cells?",
            options = listOf(
                "Membrane-bound nucleolus",
                "Ribosomes for protein translation",
                "80S cytoplasmic ribosomes",
                "Endoplasmic reticulum cisternae"
            ),
            correctIndex = 1,
            explanation = "Both prokaryotes and eukaryotes possess ribosomes, genetic material (DNA), cytoplasm, and a plasma membrane. Prokaryotes utilize 70S ribosomes while eukaryotes contain 80S cytosolic ribosomes, but both depend on ribosomes for translation.",
            difficulty = "Easy"
        ),
        BiologyQuestion(
            id = "q_cell_2",
            unitId = "unit_cells",
            chapterId = "ch_cell_structure",
            prompt = "What structural characteristic provides the strongest phylogenetic evidence that mitochondria evolved from an endosymbiotic alpha-proteobacterium?",
            options = listOf(
                "Presence of linear histone-associated chromosomes",
                "Synthesis of ATP solely through substrate-level phosphorylation",
                "Circular double-stranded DNA genome and 70S ribosomes",
                "A single surrounding phospholipid monolayer"
            ),
            correctIndex = 2,
            explanation = "Mitochondria contain their own circular, non-histone bound DNA and 70S ribosomes that are sensitive to bacterial antibiotics (such as chloramphenicol), strongly confirming endosymbiotic origin from aerobic alpha-proteobacteria.",
            difficulty = "Medium"
        ),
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
            explanation = "The electrogenic Na+/K+-ATPase hydrolyzes 1 ATP molecule to export 3 Na+ ions out of the cell while importing 2 K+ ions into the cytosol, creating both negative resting potential and the sodium gradient utilized by secondary active transporters.",
            difficulty = "Medium"
        ),
        BiologyQuestion(
            id = "q_cell_4",
            unitId = "unit_cells",
            chapterId = "ch_membrane_transport",
            prompt = "How does cholesterol maintain homeostatic membrane fluidity across fluctuating temperatures?",
            options = listOf(
                "It hydrolyzes adjacent fatty acyl tails into free glycerol at high temperatures",
                "It prevents excessive fluidity at warm temperatures and hinders close crystalline lipid packing at low temperatures",
                "It completely eliminates all lateral diffusion of integral membrane proteins",
                "It transforms the lipid bilayer into a rigid water-impermeable crystalline gel"
            ),
            correctIndex = 1,
            explanation = "Cholesterol acts as a bidirectional membrane fluidity buffer: its rigid steroid ring restrains excessive phospholipid movement at warm temperatures, while its presence prevents phospholipids from packing closely and crystallizing into a solid gel at low temperatures.",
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
            explanation = "The electron transport chain pumps protons into the mitochondrial intermembrane space. The resulting proton-motive force (electrochemical gradient) drives protons through the membrane-spanning F0 rotor of ATP synthase, causing mechanical rotation that drives ATP synthesis in the F1 subunit.",
            difficulty = "Hard"
        ),
        BiologyQuestion(
            id = "q_cell_6",
            unitId = "unit_cells",
            chapterId = "ch_cellular_respiration",
            prompt = "What is the primary metabolic fate of pyruvate under anaerobic conditions in human skeletal muscle cells?",
            options = listOf(
                "Conversion to ethanol and carbon dioxide by pyruvate decarboxylase",
                "Reduction to lactate by lactate dehydrogenase to regenerate oxidized NAD+",
                "Direct entry into the Krebs cycle as oxaloacetate",
                "Spontaneous oxidation to acetyl-phosphate"
            ),
            correctIndex = 1,
            explanation = "Under hypoxia, glycolysis requires continuous replenishment of oxidized NAD+ to prevent pathway arrest. Lactate dehydrogenase reduces pyruvate to lactate while oxidizing NADH back to NAD+, allowing substrate-level ATP generation in glycolysis to proceed.",
            difficulty = "Medium"
        ),

        // UNIT 2: GENETICS & MOLECULAR BIOLOGY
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
            id = "q_gen_3",
            unitId = "unit_genetics",
            chapterId = "ch_gene_expression",
            prompt = "What post-transcriptional modification protects eukaryotic pre-mRNA from 5' exonucleolytic degradation and assists in ribosome recruitment?",
            options = listOf(
                "Poly-A tail addition",
                "7-methylguanosine (m7G) cap",
                "Intron splicing",
                "Ubiquitin tag conjugation"
            ),
            correctIndex = 1,
            explanation = "The 7-methylguanosine cap is added via a unique 5'-to-5' triphosphate bridge to the nascent pre-mRNA transcript. It protects the RNA from 5' exonucleases and serves as the recognition tag for the eIF4F eukaryotic translation initiation complex.",
            difficulty = "Medium"
        ),
        BiologyQuestion(
            id = "q_gen_4",
            unitId = "unit_genetics",
            chapterId = "ch_gene_expression",
            prompt = "The catalytic peptidyl transferase activity that forms peptide bonds during translation is carried out by which molecular component?",
            options = listOf(
                "A ribosomal protein in the 40S small subunit",
                "The rRNA component of the large ribosomal subunit (ribozyme)",
                "The aminoacyl-tRNA synthetase enzyme",
                "Elongation Factor G (EF-G)"
            ),
            correctIndex = 1,
            explanation = "Peptidyl transferase is a ribozyme—an enzymatic catalytic RNA sequence within the 28S (eukaryotic) or 23S (prokaryotic) rRNA of the large ribosomal subunit that positions the alpha-amino group to attack the ester bond of peptidyl-tRNA.",
            difficulty = "Hard"
        ),

        // UNIT 3: EVOLUTION & ECOLOGY
        BiologyQuestion(
            id = "q_evo_1",
            unitId = "unit_evolution",
            chapterId = "ch_natural_selection",
            prompt = "In a population in Hardy-Weinberg equilibrium, if 16% of individuals express a recessive cystic fibrosis phenotype (aa), what is the frequency of heterozygous carriers (Aa)?",
            options = listOf(
                "0.16 (16%)",
                "0.48 (48%)",
                "0.36 (36%)",
                "0.24 (24%)"
            ),
            correctIndex = 1,
            explanation = "Given q^2 = 0.16, q = sqrt(0.16) = 0.4. Because p + q = 1, p = 0.6. The frequency of heterozygous carriers is 2pq = 2 * (0.6) * (0.4) = 0.48 or 48%.",
            difficulty = "Medium"
        ),
        BiologyQuestion(
            id = "q_evo_2",
            unitId = "unit_evolution",
            chapterId = "ch_natural_selection",
            prompt = "Which evolutionary phenomenon occurs when a severe catastrophic event randomly reduces population size, permanently skewing allele frequencies?",
            options = listOf(
                "Directional selection",
                "Population Bottleneck effect",
                "Balanced polymorphism",
                "Sympatric allopolyploidy"
            ),
            correctIndex = 1,
            explanation = "A population bottleneck occurs when an environmental catastrophe, hunting, or disease drastically reduces population size non-selectively. By random chance, certain alleles may be lost or overrepresented among survivors via genetic drift.",
            difficulty = "Easy"
        ),

        // UNIT 4: BOTANY
        BiologyQuestion(
            id = "q_bot_1",
            unitId = "unit_botany",
            chapterId = "ch_plant_physiology",
            prompt = "According to the Cohesion-Tension theory, what provides the fundamental driving pulling force for the upward ascent of sap in xylem vessels?",
            options = listOf(
                "Positive hydrostatic root pressure squeezing water upward from cortex cells",
                "Transpirational evaporation of water vapor through leaf stomata creating negative tension",
                "Active ATP-driven peristaltic contractions in tracheid wall fibers",
                "Capillary forces acting alone in microscopic root hairs"
            ),
            correctIndex = 1,
            explanation = "Solar-driven evaporation (transpiration) from mesophyll cell surfaces through stomata creates microscopic surface tension and negative water potential. This negative pressure pulls the continuous, cohesive water column upward through the xylem.",
            difficulty = "Medium"
        ),
        BiologyQuestion(
            id = "q_bot_2",
            unitId = "unit_botany",
            chapterId = "ch_plant_physiology",
            prompt = "Which specialized vascular cells are living at functional maturity yet lack a nucleus and ribosomes, depending upon companion cells for metabolic maintenance?",
            options = listOf(
                "Xylem vessel elements",
                "Phloem sieve-tube elements",
                "Sclerenchyma fibers",
                "Tracheids"
            ),
            correctIndex = 1,
            explanation = "Sieve-tube elements are living cells that lose their nucleus, vacuole, and ribosomes during development to facilitate low-resistance mass flow of phloem sap. Adjacent nucleated companion cells provide all necessary protein and ATP support.",
            difficulty = "Medium"
        ),

        // UNIT 5: HUMAN PHYSIOLOGY
        BiologyQuestion(
            id = "q_phys_1",
            unitId = "unit_physiology",
            chapterId = "ch_neurophysiology",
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
        BiologyQuestion(
            id = "q_phys_2",
            unitId = "unit_physiology",
            chapterId = "ch_cardiovascular",
            prompt = "According to the Frank-Starling mechanism, an increase in venous return and ventricular end-diastolic volume (EDV) causes which physiological outcome?",
            options = listOf(
                "A decrease in stroke volume due to excessive sarcomere stretching",
                "An increase in stroke volume due to optimal myofilament calcium sensitivity and actin-myosin overlap",
                "An immediate reflex decrease in total peripheral resistance",
                "Inhibition of the sinoatrial pacemaker frequency"
            ),
            correctIndex = 1,
            explanation = "The Frank-Starling Law states that greater venous return increases end-diastolic volume (preload), stretching myocardial fibers toward their optimal sarcomere length (2.2 micrometers) and increasing troponin C calcium sensitivity, resulting in greater contractile force and stroke volume.",
            difficulty = "Hard"
        )
    )
}
