import os
import re

drawable_dir = r"C:/Users/Leviathan/Downloads/BakuMeter_Simulator/BakuMeter_Simulator/app/src/main/res/drawable"

if os.path.exists(drawable_dir):
    for filename in os.listdir(drawable_dir):
        path = os.path.join(drawable_dir, filename)
        if os.path.isfile(path):
            name, ext = os.path.splitext(filename)

            # Pattern for [1-25]
            match = re.search(r"\[(\d+-\d+[a-z]?)\]", name)
            if match:
                new_base = "card_" + match.group(1).replace("-", "_")
            else:
                # General lowercase and underscore
                new_base = name.lower()
                new_base = new_base.replace(" ", "_").replace("-", "_").replace("'", "")
                new_base = re.sub(r"[^a-z0-9_]", "", new_base)
                new_base = re.sub(r"_+", "_", new_base).strip("_")

            new_filename = new_base + ext.lower()
            if new_filename != filename:
                new_path = os.path.join(drawable_dir, new_filename)
                print(f"Renaming: {filename} -> {new_filename}")
                if os.path.exists(new_path):
                    os.remove(new_path)
                os.rename(path, new_path)
