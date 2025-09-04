extends Node


# Tests The Plugin Integration

func _ready():
	if Engine.has_singleton("GodotMozilla"):
		var singleton = Engine.get_singleton("GodotMozilla")
		var p =singleton.myCustomFunction("Hello World")
		print_debug(p) 
		
		var err = singleton.helloWorld("https://www.google.com") # works
		if err == OK:
			print(err)
		else:
			print(err)
	else: printerr("Plugin not detected")
