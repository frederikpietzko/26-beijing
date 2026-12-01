package equality

data class ChatId(val value: Long)
data class MessageId(val value: Long)

class Chat(val id: ChatId)
class Message(val id: MessageId, val chatId: ChatId)

fun markAsRead(message: Message) = println("read ${message.id}")

fun onOpen(chat: Chat, message: Message) {
    if (message.id == chat.id) {
        markAsRead(message)
    }
}

fun onOpenFixed(chat: Chat, message: Message) {
    if (message.chatId == chat.id) {
        markAsRead(message)
    }
}
