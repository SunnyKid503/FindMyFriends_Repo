package RimaChouchene.Find_My_Friends.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import RimaChouchene.Find_My_Friends.model.NotifInfo;

public class SQLiteService extends SQLiteOpenHelper {

    public static final int DATABASE_VERSION = 4;
    public static final String DATABASE_NAME = "find_my_friends.db";
    private static final String SQL_CREATE_POSITION = "CREATE TABLE IF NOT EXISTS " + NotifTableInfo.TABLE_NAME + "(\n" +
            "    "+ NotifTableInfo.ID_ATTRIBUTE_NAME +" INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
            "    "+ NotifTableInfo.LATITUDE_ATTRIBUTE_NAME + " TEXT NOT NULL,\n" +
            "    "+ NotifTableInfo.LONGITUDE_ATTRIBUTE_NAME +" TEXT NOT NULL,\n" +
            "    " + NotifTableInfo.PHONE_ATTRIBUTE_NAME + " TEXT NOT NULL,\n" +
            "    " + NotifTableInfo.RECEPTION_DATE_ATTRIBUTE_NAME + " TEXT NOT NULL\n" +
            ")";

    @Override
    public void setLookasideConfig(int slotSize, int slotCount) {
            super.setLookasideConfig(slotSize, slotCount);
    }

    private static final String SQL_DELETE_POSITION =
            "DROP TABLE IF EXISTS " + NotifTableInfo.TABLE_NAME;
    public SQLiteService(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(SQL_CREATE_POSITION);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL(SQL_DELETE_POSITION);
        onCreate(sqLiteDatabase);
    }

}