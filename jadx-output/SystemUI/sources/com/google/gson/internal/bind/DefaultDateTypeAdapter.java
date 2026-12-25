package com.google.gson.internal.bind;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.JavaVersion;
import com.google.gson.internal.PreJava9DateFormatProvider;
import com.google.gson.internal.bind.util.ISO8601Utils;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DefaultDateTypeAdapter<T extends Date> extends TypeAdapter {
    public List dateFormats;
    public DateType dateType;

    @Override // com.google.gson.TypeAdapter
    public final Object read(JsonReader jsonReader) throws IOException {
        Date date;
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String strNextString = jsonReader.nextString();
        synchronized (this.dateFormats) {
            try {
                Iterator it = this.dateFormats.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        try {
                            date = ISO8601Utils.parse(strNextString, new ParsePosition(0));
                            break;
                        } catch (ParseException e) {
                            DateTypeAdapter$$ExternalSyntheticBUOutline0.m(ActivityResultRegistry$$ExternalSyntheticOutline0.m("Failed parsing '", strNextString, "' as Date; at path "), jsonReader.getPreviousPath(), e);
                            return null;
                        }
                    }
                    try {
                        date = ((DateFormat) it.next()).parse(strNextString);
                    } catch (ParseException unused) {
                    }
                }
            } finally {
            }
        }
        return this.dateType.deserialize(date);
    }

    public final String toString() {
        DateFormat dateFormat = (DateFormat) this.dateFormats.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            jsonWriter.nullValue();
            return;
        }
        DateFormat dateFormat = (DateFormat) ((ArrayList) this.dateFormats).get(0);
        synchronized (this.dateFormats) {
            str = dateFormat.format(date);
        }
        jsonWriter.value(str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class DateType {
        public static final AnonymousClass1 DATE = new AnonymousClass1(Date.class);
        public final Class dateClass;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.google.gson.internal.bind.DefaultDateTypeAdapter$DateType$1, reason: invalid class name */
        public final class AnonymousClass1 extends DateType {
            @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType
            public final Date deserialize(Date date) {
                return date;
            }
        }

        public DateType(Class cls) {
            this.dateClass = cls;
        }

        public final TypeAdapterFactory createAdapterFactory(int i, int i2) {
            DefaultDateTypeAdapter defaultDateTypeAdapter = new DefaultDateTypeAdapter();
            ArrayList arrayList = new ArrayList();
            defaultDateTypeAdapter.dateFormats = arrayList;
            defaultDateTypeAdapter.dateType = this;
            Locale locale = Locale.US;
            arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
            if (!Locale.getDefault().equals(locale)) {
                arrayList.add(DateFormat.getDateTimeInstance(i, i2));
            }
            if (JavaVersion.majorJavaVersion >= 9) {
                arrayList.add(PreJava9DateFormatProvider.getUSDateTimeFormat(i, i2));
            }
            return TypeAdapters.newFactory(this.dateClass, defaultDateTypeAdapter);
        }

        public abstract Date deserialize(Date date);

        public final TypeAdapterFactory createAdapterFactory(String str) {
            DefaultDateTypeAdapter defaultDateTypeAdapter = new DefaultDateTypeAdapter();
            ArrayList arrayList = new ArrayList();
            defaultDateTypeAdapter.dateFormats = arrayList;
            defaultDateTypeAdapter.dateType = this;
            Locale locale = Locale.US;
            arrayList.add(new SimpleDateFormat(str, locale));
            if (!Locale.getDefault().equals(locale)) {
                arrayList.add(new SimpleDateFormat(str));
            }
            VarHandle.storeStoreFence();
            return TypeAdapters.newFactory(this.dateClass, defaultDateTypeAdapter);
        }
    }
}
