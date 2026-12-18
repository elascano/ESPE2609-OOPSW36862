# @author Paucar Matias, ByteWorks, @ESPE
import os

from dotenv import load_dotenv
from pymongo import MongoClient

load_dotenv()

client = MongoClient(os.environ["MONGODB_URI"])
customer_collection = client["opp"]["Customer"]
