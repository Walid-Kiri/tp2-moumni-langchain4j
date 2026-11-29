Utilisation de l’IA pendant le TP 2
J’ai utilisé ChatGPT pour comprendre certaines consignes et adapter les exemples du cours. L’IA m’a notamment proposé du code pour récupérer le nombre de tokens avec ChatResponse et calculer le coût d’une requête. J’ai lancé les tests dans IntelliJ et vérifié les valeurs affichées dans la console.

J’ai aussi rencontré deux problèmes pendant les tests :
- Traducteur. Quand Gemini a renvoyé l’erreur 429 RESOURCE_EXHAUSTED, ChatGPT m’a aidé à comprendre que j’avais atteint le quota du modèle. J’ai relancé le test avec gemini-3.5-flash-lite et obtenu « Hello » en anglais et « Hola » en espagnol.
- Embeddings. Le modèle local affichait ses six scores, mais l’appel à Google échouait avec une TimeoutException. En relisant mon code avec l’IA, j’ai repéré que j’avais écrit Duration.ofMillis(30) alors que je voulais attendre 30 secondes. Après le passage à Duration.ofSeconds(30), j’ai obtenu les six scores Google et j’ai pu les comparer aux scores locaux.
  Pour le compte rendu, ChatGPT m’a aidé à repérer dans le journal météo les appels à getCoordonnees et à isPluiePrevue, puis à expliquer leur rôle à partir de ma sortie de console.