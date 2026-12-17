import asyncio
import getpass

from telegram import Bot
from telegram.error import TelegramError


async def main():
    token = getpass.getpass("Bot token (hidden): ").strip()
    chat_id = input("Chat ID (so): ").strip()
    if not chat_id.lstrip("-").isdigit():
        print("Chat ID phai la so")
        return
    try:
        await Bot(token).send_message(chat_id=int(chat_id), text="Lab 6 | Tin nhan thu nghiem")
        print("Sent")
    except TelegramError as e:
        print("[LOI]", type(e).__name__)


asyncio.run(main())
