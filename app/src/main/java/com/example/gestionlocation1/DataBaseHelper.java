package com.example.gestionlocation1;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;

public class DataBaseHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "gestionLocation.db";
    public static final String TABLE_LOC = "locuteur_table";
    public static final String TABLE_CAT = "category_table";
    public static final String TABLE_LOCA = "location_table";
    public static final String TABLE_CONT = "contrat_table";
    public static final String TABLE_CL = "info_client_table";
    private static final int DATABASE_VERSION = 4;

    public DataBaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE IF NOT EXISTS " + TABLE_LOC + " (" +
                        "id_locateur INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "cin INTEGER, " +
                        "nom TEXT, " +
                        "prenom TEXT, " +
                        "telephone TEXT, " +
                        "email TEXT, " +
                        "adresse TEXT, " +
                        "password TEXT" +
                        ")"
        );
        db.execSQL(
                "CREATE TABLE " + TABLE_CAT + " (" +
                        "categorie_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "nom_cat TEXT, " +
                        "description_cat TEXT" +
                        ")"
        );
        db.execSQL(
                "CREATE TABLE IF NOT EXISTS " + TABLE_LOCA + " (" +
                        "id_bien INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "titre TEXT NOT NULL, " +
                        "description TEXT, " +
                        "adresse TEXT, " +
                        "type VARCHAR(255), "+
                        "prix_location REAL, " +
                        "etat TEXT DEFAULT 'disponible', " +
                        "id_locateur INTEGER, " +
                        "FOREIGN KEY (id_locateur) REFERENCES " + TABLE_LOC + "(id_locateur)" +
                        ")"
        );
        db.execSQL(
                "CREATE TABLE IF NOT EXISTS " + TABLE_CONT + " (" +
                        "id_contrat INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "date_debut TEXT, " +
                        "date_fin TEXT, " +
                        "montant REAL, " +
                        "id_client INTEGER, " +
                        "id_bien INTEGER, " +
                        "id_locateur INTEGER, " +
                        "FOREIGN KEY (id_client) REFERENCES " + TABLE_CL + "(id_client), " +
                        "FOREIGN KEY (id_bien) REFERENCES " + TABLE_LOCA + "(id_bien), " +
                        "FOREIGN KEY (id_locateur) REFERENCES " + TABLE_LOC + "(id_locateur)" +
                        ")"
        );
        db.execSQL(
                "CREATE TABLE IF NOT EXISTS " + TABLE_CL + " (" +
                        "id_client INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "nom TEXT, " +
                        "prenom TEXT, " +
                        "cin TEXT, " +
                        "telephone TEXT, " +
                        "email TEXT, " +
                        "adresse TEXT" +
                        ")"
        );
    }

    @Override
    public void onUpgrade(@NonNull SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOC);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CAT);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOCA);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONT);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CL);
        onCreate(db);
    }

    public long addLocateur(String cin, String nom, String prenom, String telephone, String email, String adresse, String password) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("cin", cin);
        values.put("nom", nom);
        values.put("prenom", prenom);
        values.put("telephone", telephone);
        values.put("email", email);
        values.put("adresse", adresse);
        values.put("password", password);
        return db.insert(TABLE_LOC, null, values);
    }

    public long addCategory(String nom_cat, String description_cat) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nom_cat", nom_cat);
        values.put("description_cat", description_cat);
        return db.insert(TABLE_CAT, null, values);
    }

    public long addLocation(String titre, String description, String adresse, String type, double prix_location,
                            String etat, long id_locateur) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("titre", titre);
        values.put("description", description);
        values.put("adresse", adresse);
        values.put("type", type);
        values.put("prix_location", prix_location);
        values.put("etat", etat);
        values.put("id_locateur", id_locateur);
        return db.insert(TABLE_LOCA, null, values);
    }

    public long updateLocation(int id, String titre, String description, String adresse, String type, double prix, String etat) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("titre", titre);
        values.put("description", description);
        values.put("adresse", adresse);
        values.put("type", type);
        values.put("prix_location", prix);
        values.put("etat", etat);
        return db.update(TABLE_LOCA, values, "id_bien=?", new String[]{String.valueOf(id)});
    }

    // Helper method to update only the status
    public long updateLocationStatus(int id, String etat) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("etat", etat);
        return db.update(TABLE_LOCA, values, "id_bien=?", new String[]{String.valueOf(id)});
    }

    public Location getLocation(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_LOCA, new String[]{"id_bien", "titre", "description", "adresse", "type", "prix_location", "etat", "id_locateur"}, "id_bien=?", new String[]{String.valueOf(id)}, null, null, null, null);
        if (cursor != null)
            cursor.moveToFirst();

        Location location = new Location(
                cursor.getInt(0),
                cursor.getString(1),
                cursor.getString(2),
                cursor.getString(3),
                cursor.getString(4),
                cursor.getDouble(5),
                cursor.getString(6),
                0,
                cursor.getInt(7)
        );
        cursor.close();
        return location;
    }

    public List<Location> getAllLocations() {
        List<Location> locations = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_LOCA, null);

        if (cursor.moveToFirst()) {
            do {
                int idIndex = cursor.getColumnIndex("id_bien");
                int titreIndex = cursor.getColumnIndex("titre");
                int descriptionIndex = cursor.getColumnIndex("description");
                int adresseIndex = cursor.getColumnIndex("adresse");
                int typeIndex = cursor.getColumnIndex("type");
                int prixIndex = cursor.getColumnIndex("prix_location");
                int etatIndex = cursor.getColumnIndex("etat");
                int locateurIdIndex = cursor.getColumnIndex("id_locateur");

                if (idIndex != -1 && titreIndex != -1 && descriptionIndex != -1 &&
                    adresseIndex != -1 && typeIndex != -1 && prixIndex != -1 &&
                    etatIndex != -1 && locateurIdIndex != -1) {

                    Location location = new Location(
                        cursor.getInt(idIndex),
                        cursor.getString(titreIndex),
                        cursor.getString(descriptionIndex),
                        cursor.getString(adresseIndex),
                        cursor.getString(typeIndex),
                        cursor.getDouble(prixIndex),
                        cursor.getString(etatIndex),
                        0, // id_category (not in table anymore based on addLocation)
                        cursor.getInt(locateurIdIndex)
                    );
                    locations.add(location);
                }
            } while (cursor.moveToNext());
        }
        cursor.close();
        return locations;
    }

    // Nouvelle méthode pour récupérer uniquement les locations disponibles
    public List<Location> getAvailableLocations() {
        List<Location> locations = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        // On filtre sur l'état 'disponible' (case insensitive pour être sûr)
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_LOCA + " WHERE etat LIKE 'Disponible'", null);

        if (cursor.moveToFirst()) {
            do {
                int idIndex = cursor.getColumnIndex("id_bien");
                int titreIndex = cursor.getColumnIndex("titre");
                int descriptionIndex = cursor.getColumnIndex("description");
                int adresseIndex = cursor.getColumnIndex("adresse");
                int typeIndex = cursor.getColumnIndex("type");
                int prixIndex = cursor.getColumnIndex("prix_location");
                int etatIndex = cursor.getColumnIndex("etat");
                int locateurIdIndex = cursor.getColumnIndex("id_locateur");

                if (idIndex != -1 && titreIndex != -1 && descriptionIndex != -1 &&
                    adresseIndex != -1 && typeIndex != -1 && prixIndex != -1 &&
                    etatIndex != -1 && locateurIdIndex != -1) {

                    Location location = new Location(
                        cursor.getInt(idIndex),
                        cursor.getString(titreIndex),
                        cursor.getString(descriptionIndex),
                        cursor.getString(adresseIndex),
                        cursor.getString(typeIndex),
                        cursor.getDouble(prixIndex),
                        cursor.getString(etatIndex),
                        0,
                        cursor.getInt(locateurIdIndex)
                    );
                    locations.add(location);
                }
            } while (cursor.moveToNext());
        }
        cursor.close();
        return locations;
    }

    public long addContrat(String date_debut, String date_fin, double montant,
                           long id_client, long id_bien, long id_locateur) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("date_debut", date_debut);
        values.put("date_fin", date_fin);
        values.put("montant", montant);
        values.put("id_client", id_client);
        values.put("id_bien", id_bien);
        values.put("id_locateur", id_locateur);
        return db.insert(TABLE_CONT, null, values);
    }

    public Contrat getContratByLocationId(int locationId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_CONT, null, "id_bien=?", new String[]{String.valueOf(locationId)}, null, null, null, null);
        
        if (cursor != null && cursor.moveToFirst()) {
            int idIndex = cursor.getColumnIndex("id_contrat");
            int dateDebutIndex = cursor.getColumnIndex("date_debut");
            int dateFinIndex = cursor.getColumnIndex("date_fin");
            int montantIndex = cursor.getColumnIndex("montant");
            int clientIndex = cursor.getColumnIndex("id_client");
            int bienIndex = cursor.getColumnIndex("id_bien");
            int locateurIndex = cursor.getColumnIndex("id_locateur");

            if (idIndex != -1) {
                 Contrat contrat = new Contrat(
                        cursor.getInt(idIndex),
                        cursor.getString(dateDebutIndex),
                        cursor.getString(dateFinIndex),
                        cursor.getDouble(montantIndex),
                        cursor.getInt(clientIndex),
                        cursor.getInt(bienIndex),
                        cursor.getInt(locateurIndex)
                );
                cursor.close();
                return contrat;
            }
        }
        if (cursor != null) cursor.close();
        return null;
    }

    public long addInfoClient(String nom, String prenom, String cin, String telephone, String email, String adresse) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nom", nom);
        values.put("prenom", prenom);
        values.put("cin", cin);
        values.put("telephone", telephone);
        values.put("email", email);
        values.put("adresse", adresse);
        return db.insert(TABLE_CL, null, values);
    }
    
    public Cursor getClientInfo(int clientId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_CL, null, "id_client=?", new String[]{String.valueOf(clientId)}, null, null, null, null);
    }

    public boolean checkLocateur(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_LOC + " WHERE email = ? AND password = ?", new String[]{email, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public void deleteLocation(int id_location) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(TABLE_LOCA, "id_bien = ?", new String[]{String.valueOf(id_location)});
    }
}