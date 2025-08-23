package id.co.kredibel;

import android.app.Application;
import androidx.room.Room;
import com.github.tamir7.contacts.Contacts;
import id.co.kredibel.model.data.local.AppDatabase;

/* loaded from: classes.dex */
public class KredibelApp extends Application {
    public static AppDatabase db;

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        Contacts.initialize(this);
        db = (AppDatabase) Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "kredibel").allowMainThreadQueries().build();
    }
}
