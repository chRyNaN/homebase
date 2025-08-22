package codes.chriskeenan.home.client.app.shared.api.list

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query

public interface ListsApi {
    // Lists
    @GET("list/lists")
    public suspend fun listLists(): List<ListBoard>

    @POST("list/lists")
    public suspend fun createList(@Body body: CreateListRequest): ListBoard

    @GET("list/lists/{list_id}")
    public suspend fun getList(@Path("list_id") listId: String): ListBoard

    @PATCH("list/lists/{list_id}")
    public suspend fun updateList(
        @Path("list_id") listId: String,
        @Body body: UpdateListRequest
    ): ListBoard

    @DELETE("list/lists/{list_id}")
    public suspend fun deleteList(@Path("list_id") listId: String)

    // Columns (States)
    @GET("list/lists/{list_id}/columns")
    public suspend fun listColumns(@Path("list_id") listId: String): List<ListColumn>

    @POST("list/lists/{list_id}/columns")
    public suspend fun createColumn(
        @Path("list_id") listId: String,
        @Body body: CreateColumnRequest
    ): ListColumn

    @GET("list/lists/{list_id}/columns/{column_id}")
    public suspend fun getColumn(
        @Path("list_id") listId: String,
        @Path("column_id") columnId: String
    ): ListColumn

    @PATCH("list/lists/{list_id}/columns/{column_id}")
    public suspend fun updateColumn(
        @Path("list_id") listId: String,
        @Path("column_id") columnId: String,
        @Body body: UpdateColumnRequest
    ): ListColumn

    @DELETE("list/lists/{list_id}/columns/{column_id}")
    public suspend fun deleteColumn(
        @Path("list_id") listId: String,
        @Path("column_id") columnId: String
    )

    // Items
    @GET("list/lists/{list_id}/items")
    public suspend fun listItems(
        @Path("list_id") listId: String,
        @Query("column_id") columnId: String? = null,
        @Query("assignee_id") assigneeId: String? = null,
        @Query("label") label: String? = null
    ): List<ListItem>

    @POST("list/lists/{list_id}/items")
    public suspend fun createItem(
        @Path("list_id") listId: String,
        @Body body: CreateItemRequest
    ): ListItem

    @GET("list/lists/{list_id}/items/{item_id}")
    public suspend fun getItem(
        @Path("list_id") listId: String,
        @Path("item_id") itemId: String
    ): ListItem

    @PATCH("list/lists/{list_id}/items/{item_id}")
    public suspend fun updateItem(
        @Path("list_id") listId: String,
        @Path("item_id") itemId: String,
        @Body body: UpdateItemRequest
    ): ListItem

    @DELETE("list/lists/{list_id}/items/{item_id}")
    public suspend fun deleteItem(
        @Path("list_id") listId: String,
        @Path("item_id") itemId: String
    )

    @POST("list/lists/{list_id}/items/{item_id}/move")
    public suspend fun moveItem(
        @Path("list_id") listId: String,
        @Path("item_id") itemId: String,
        @Body body: MoveItemRequest
    ): ListItem

    // Sharing
    @GET("list/lists/{list_id}/members")
    public suspend fun listMembers(@Path("list_id") listId: String): List<ListMember>

    @POST("list/lists/{list_id}/members")
    public suspend fun addMember(
        @Path("list_id") listId: String,
        @Body body: AddMemberRequest
    ): ListMember

    @PATCH("list/lists/{list_id}/members/{user_id}")
    public suspend fun updateMemberRole(
        @Path("list_id") listId: String,
        @Path("user_id") userId: String,
        @Body body: UpdateMemberRoleRequest
    ): ListMember

    @DELETE("list/lists/{list_id}/members/{user_id}")
    public suspend fun removeMember(
        @Path("list_id") listId: String,
        @Path("user_id") userId: String
    )
}