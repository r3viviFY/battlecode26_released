import pandas as pd
import matplotlib.pyplot as plt
import os
import json
data = {
    "max": [],
    "average":[],
    "min": [],
}
files = os.listdir("../generations/")
files.sort(key=lambda x: int(x.removesuffix(".json")))
for file_name in files:
    file_path = os.path.join("../generations/",file_name)
    with open(file_path,'r') as file:
        contents = json.load(file)
        data["max"].append(contents["data"]["max"])
        data["average"].append(contents["data"]["average"])
        data["min"].append(contents["data"]["min"])
df = pd.DataFrame(data)
print(df.corr())
df.plot()
plt.show()