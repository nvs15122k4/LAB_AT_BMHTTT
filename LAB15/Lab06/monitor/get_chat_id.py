import asyncio
import getpass

from telegram import Bot
from telegram.error import InvalidToken, NetworkError, TelegramError, TimedOut


async def main():
    token = getpass.getpass("Bot token (hidden): ").strip()
    bot = Bot(token)
    try:
        me = await bot.get_me()
        print("Bot:", "@" + me.username)
        updates = await bot.get_updates(timeout=10)
    except InvalidToken:
        print("[LOI] Token sai")
        return
    except (NetworkError, TimedOut):
        print("[LOI] NetworkError / TimedOut - kiem tra Internet")
        return
    except TelegramError as e:
        print("[LOI]", type(e).__name__)
        return
    found = False
    for u in updates:
        msg = u.message
        if msg and msg.text and msg.text.split()[0] in ("/start", "/id"):
            print("Type:", msg.chat.type, "| Chat ID:", msg.chat.id)
            found = True
    if not found:
        print("Chua thay /start - gui /start cho bot roi chay lai")


asyncio.run(main())
