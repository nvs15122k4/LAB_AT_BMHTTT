import asyncio
import getpass

import psutil
from telegram import Bot
from telegram.error import TelegramError


async def main():
    token = getpass.getpass("Bot token (hidden): ").strip()
    chat_id = int(input("Chat ID (so): ").strip())
    bot = Bot(token)
    for n in (1, 2, 3):
        cpu = psutil.cpu_percent(interval=1)
        ram = psutil.virtual_memory().percent
        text = f"Lab 6 | Sample {n}\nCPU: {cpu}%\nRAM: {ram}%"
        try:
            await bot.send_message(chat_id=chat_id, text=text)
            print(f"Sent Sample {n}: CPU {cpu}% RAM {ram}%")
        except TelegramError as e:
            print("[LOI]", type(e).__name__)
            return
        if n < 3:
            await asyncio.sleep(60)


asyncio.run(main())
