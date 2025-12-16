
Feature: filtre Functionality

  @order4
Scenario: Filtrage des produits par nom A->Z après login
Given Je suis connecté avec des identifiants valides
When Je filtre les produits par "Name (A to Z)"
Then Les produits doivent être triés par nom de A à Z
