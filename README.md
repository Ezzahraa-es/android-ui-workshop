# android-ui-workshop

---

# **Exercice 1 — Calculatrice (LinearLayout)**

### Description
Une simple application de calculatrice qui permet d’additionner et de soustraire deux nombres, en utilisant **LinearLayout** pour organiser les éléments verticalement.

### Interface
- Deux champs numériques (`EditText`)
- Deux boutons (`Additionner` / `Soustraire`)
- Un `TextView` pour afficher le résultat

### Fonctionnalités
- Validation des champs vides
- Calcul dynamique selon le bouton cliqué
- Message d’erreur si un champ est vide (via `Toast`)

### Technologies utilisées
- **Layout :** LinearLayout  
- **Langage :** Kotlin  
- **Widgets :** TextView, EditText, Button, Toast


---
# Exercice 2 — Profil Utilisateur (ConstraintLayout)

### Description
Créer une application Android affichant un profil utilisateur avec une photo, un nom et un email.L’utilisateur peut modifier ses informations via des champs de texte et enregistrer les changements.
Ce projet met en pratique l’utilisation du ConstraintLayout pour concevoir une interface moderne et bien structurée.

## Interface de l’application

L’écran principal contient :
- Une **photo de profil** (ImageView)
- Deux **TextView** affichant le nom et l’email actuels
- Trois **EditText** pour modifier nom, email et téléphone
- Un **bouton “Enregistrer”** pour sauvegarder les changements


## Fonctionnalités principales

-Affichage du profil | Affiche le nom, l’email et une image de profil |
-Modification | L’utilisateur peut modifier son nom, son email et son téléphone |
-Enregistrement | Met à jour les informations affichées en haut |
-Validation | Vérifie que les champs ne sont pas vides |
-Toast | Affiche des messages de succès ou d’erreur |

##  Détails techniques

- **ImageView** centrée en haut  
- **TextView** (nom et email) sous l’image  
- Trois **paires** (Label + EditText) pour nom, email, téléphone  
- Un **Button** centré pour enregistrer  

---

# Exercice 2 — Challenge : Application de Contact

## Description
Créer une application Android permettant d’ajouter un contact avec ses informations personnelles, de choisir une catégorie, d’afficher le résultat formaté et de réinitialiser le formulaire.
L’application utilise **ConstraintLayout** pour un positionnement moderne, flexible et responsive.


### Interface:
- Interface complète avec :
  - Champs `EditText` pour les entrées utilisateur
  - `RadioGroup` pour la catégorie
  - Deux boutons (Ajouter / Réinitialiser)
  - `TextView` d’affichage


## Fonctionnalités principales

-Ajouter un contact | Saisie des informations d’un contact (nom, téléphone, email, adresse, catégorie) |
-Validation des champs | Vérifie que tous les champs sont remplis avant l’ajout |
-Sélection de catégorie | RadioButtons : Ami, Famille, Travail |
-Affichage formaté | Affiche les informations du contact dans une zone de texte |
-Réinitialisation | Vide tous les champs et efface l’affichage |
-Toast | Messages de confirmation ou d’erreur selon les actions |



