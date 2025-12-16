Feature: Sidebar Navigation
  @order5
  Scenario: Cliquer sur About
    Given Je suis connecté avec des identifiants valides
    When Je clique sur About dans le sidebar
    Then La page About doit s'ouvrir
