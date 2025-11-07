@echo off
   echo Extrayendo base de datos...
   C:\Users\santi\AppData\Local\Android\Sdk\platform-tools\adb.exe -s X47TXSGEZXVSJRHI exec-out run-as com.incade.myapplication cat databases/AutosDB > AutosDB.db
   echo Listo! Base de datos actualizada.
   pause