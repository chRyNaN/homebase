package codes.chriskeenan.home.client.app.shared.api.list

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query

public interface ListsNetworkService {

    // Lists
    @POST("lists/board")
    public suspend fun createBoard(
        @Body body: CreateListRequest
    ): ListBoard

    @GET("lists/boards")
    public suspend fun getBoards(): List<ListBoard>

    @GET("lists/board/{board_id}")
    public suspend fun getBoard(
        @Path("board_id") boardId: String
    ): ListBoard

    @PATCH("lists/board/{board_id}")
    public suspend fun updateBoard(
        @Path("board_id") boardId: String,
        @Body body: UpdateListRequest
    ): ListBoard

    @DELETE("lists/board/{board_id}")
    public suspend fun deleteBoard(
        @Path("board_id") boardId: String
    )

    // Columns (States)
    @POST("lists/board/{board_id}/column")
    public suspend fun createColumn(
        @Path("board_id") boardId: String,
        @Body body: CreateColumnRequest
    ): ListColumn

    @PATCH("lists/board/{board_id}/column/{column_id}")
    public suspend fun updateColumn(
        @Path("board_id") boardId: String,
        @Path("column_id") columnId: String,
        @Body body: UpdateColumnRequest
    ): ListColumn

    @DELETE("lists/board/{board_id}/column/{column_id}")
    public suspend fun deleteColumn(
        @Path("board_id") boardId: String,
        @Path("column_id") columnId: String
    )

    // Items
    @GET("lists/board/{board_id}/items")
    public suspend fun listItems(
        @Path("board_id") boardId: String,
        @Query("column_id") columnId: String? = null,
        @Query("assignee_id") assigneeId: String? = null,
        @Query("label") label: String? = null
    ): List<ListItem>

    @POST("lists/board/{board_id}/item")
    public suspend fun createItem(
        @Path("board_id") boardId: String,
        @Body body: CreateItemRequest
    ): ListItem

    @GET("lists/board/{board_id}/item/{item_id}")
    public suspend fun getItem(
        @Path("board_id") boardId: String,
        @Path("item_id") itemId: String
    ): ListItem

    @PATCH("lists/board/{board_id}/item/{item_id}")
    public suspend fun updateItem(
        @Path("board_id") boardId: String,
        @Path("item_id") itemId: String,
        @Body body: UpdateItemRequest
    ): ListItem

    @DELETE("lists/board/{board_id}/item/{item_id}")
    public suspend fun deleteItem(
        @Path("board_id") boardId: String,
        @Path("item_id") itemId: String
    )

    @POST("lists/board/{board_id}/item/{item_id}/move")
    public suspend fun moveItem(
        @Path("board_id") boardId: String,
        @Path("item_id") itemId: String,
        @Body body: MoveItemRequest
    ): ListItem

    // Sharing
    @GET("lists/board/{board_id}/members")
    public suspend fun listMembers(
        @Path("board_id") boardId: String
    ): List<ListMember>

    @POST("lists/board/{board_id}/member")
    public suspend fun addMember(
        @Path("board_id") boardId: String,
        @Body body: AddMemberRequest
    ): ListMember

    @PATCH("lists/board/{board_id}/member/{user_id}")
    public suspend fun updateMemberRole(
        @Path("board_id") boardId: String,
        @Path("user_id") userId: String,
        @Body body: UpdateMemberRoleRequest
    ): ListMember

    @DELETE("lists/board/{board_id}/member/{user_id}")
    public suspend fun removeMember(
        @Path("board_id") boardId: String,
        @Path("user_id") userId: String
    )
}