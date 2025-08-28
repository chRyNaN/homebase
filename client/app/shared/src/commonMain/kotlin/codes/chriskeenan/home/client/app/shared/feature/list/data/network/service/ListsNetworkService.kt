package codes.chriskeenan.home.client.app.shared.feature.list.data.network.service

import codes.chriskeenan.home.client.app.shared.core.data.network.annotation.AuthRequired
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.AddMemberRequest
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.CreateColumnRequest
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.CreateItemRequest
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.CreateListRequest
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListBoard
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListColumn
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListItem
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListMember
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.MoveItemRequest
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.UpdateColumnRequest
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.UpdateItemRequest
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.UpdateListRequest
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.UpdateMemberRoleRequest
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query

public interface ListsNetworkService {

    // Lists
    @AuthRequired
    @POST("lists/board")
    public suspend fun createBoard(
        @Body body: CreateListRequest
    ): NetworkListBoard

    @AuthRequired
    @GET("lists/boards")
    public suspend fun getBoards(): List<NetworkListBoard>

    @AuthRequired
    @GET("lists/board/{board_id}")
    public suspend fun getBoard(
        @Path("board_id") boardId: String
    ): NetworkListBoard

    @AuthRequired
    @PATCH("lists/board/{board_id}")
    public suspend fun updateBoard(
        @Path("board_id") boardId: String,
        @Body body: UpdateListRequest
    ): NetworkListBoard

    @AuthRequired
    @DELETE("lists/board/{board_id}")
    public suspend fun deleteBoard(
        @Path("board_id") boardId: String
    )

    // Columns (States)
    @AuthRequired
    @POST("lists/board/{board_id}/column")
    public suspend fun createColumn(
        @Path("board_id") boardId: String,
        @Body body: CreateColumnRequest
    ): NetworkListColumn

    @AuthRequired
    @PATCH("lists/board/{board_id}/column/{column_id}")
    public suspend fun updateColumn(
        @Path("board_id") boardId: String,
        @Path("column_id") columnId: String,
        @Body body: UpdateColumnRequest
    ): NetworkListColumn

    @AuthRequired
    @DELETE("lists/board/{board_id}/column/{column_id}")
    public suspend fun deleteColumn(
        @Path("board_id") boardId: String,
        @Path("column_id") columnId: String
    )

    // Items
    @AuthRequired
    @GET("lists/board/{board_id}/items")
    public suspend fun listItems(
        @Path("board_id") boardId: String,
        @Query("column_id") columnId: String? = null,
        @Query("assignee_id") assigneeId: String? = null,
        @Query("label") label: String? = null
    ): List<NetworkListItem>

    @AuthRequired
    @POST("lists/board/{board_id}/item")
    public suspend fun createItem(
        @Path("board_id") boardId: String,
        @Body body: CreateItemRequest
    ): NetworkListItem

    @AuthRequired
    @GET("lists/board/{board_id}/item/{item_id}")
    public suspend fun getItem(
        @Path("board_id") boardId: String,
        @Path("item_id") itemId: String
    ): NetworkListItem

    @AuthRequired
    @PATCH("lists/board/{board_id}/item/{item_id}")
    public suspend fun updateItem(
        @Path("board_id") boardId: String,
        @Path("item_id") itemId: String,
        @Body body: UpdateItemRequest
    ): NetworkListItem

    @AuthRequired
    @DELETE("lists/board/{board_id}/item/{item_id}")
    public suspend fun deleteItem(
        @Path("board_id") boardId: String,
        @Path("item_id") itemId: String
    )

    @AuthRequired
    @POST("lists/board/{board_id}/item/{item_id}/move")
    public suspend fun moveItem(
        @Path("board_id") boardId: String,
        @Path("item_id") itemId: String,
        @Body body: MoveItemRequest
    ): NetworkListItem

    // Sharing
    @AuthRequired
    @GET("lists/board/{board_id}/members")
    public suspend fun listMembers(
        @Path("board_id") boardId: String
    ): List<NetworkListMember>

    @AuthRequired
    @POST("lists/board/{board_id}/member")
    public suspend fun addMember(
        @Path("board_id") boardId: String,
        @Body body: AddMemberRequest
    ): NetworkListMember

    @AuthRequired
    @PATCH("lists/board/{board_id}/member/{user_id}")
    public suspend fun updateMemberRole(
        @Path("board_id") boardId: String,
        @Path("user_id") userId: String,
        @Body body: UpdateMemberRoleRequest
    ): NetworkListMember

    @AuthRequired
    @DELETE("lists/board/{board_id}/member/{user_id}")
    public suspend fun removeMember(
        @Path("board_id") boardId: String,
        @Path("user_id") userId: String
    )
}