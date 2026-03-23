import com.apollographql.apollo3.ApolloClient

object ApolloClientProvider {

    val client = ApolloClient.Builder()
        .serverUrl("https://graphql.anilist.co")
        .build()
}