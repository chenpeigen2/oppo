package com.oplus.systemui.aod.bitmoji.download.item;

import android.database.Cursor;
import android.net.Uri;
import com.oplus.utrace.lib.HLogConst;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Sticker {
    public String mName;
    public String mPackId;
    public Uri mUri;

    public static Sticker createFromCursor(Cursor cursor, String str) {
        Sticker sticker = new Sticker();
        Uri uriBuild = Uri.parse(cursor.getString(cursor.getColumnIndexOrThrow("uri"))).buildUpon().appendQueryParameter("image_format", "webp").appendQueryParameter(HLogConst.KEY_SIZE, "normal").build();
        sticker.mUri = uriBuild;
        sticker.mPackId = str;
        sticker.mName = uriBuild.getLastPathSegment();
        return sticker;
    }

    public String getName() {
        return this.mName;
    }

    public Uri getUri() {
        return this.mUri;
    }
}
