package com.oplus.systemui.aod.bitmoji.download.item;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import java.io.File;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class Pack {
    public final String mId;
    public boolean mIsNew;
    public boolean mNeedsUpdate;
    public final HashMap mStickerMap;

    public Pack(JSONObject jSONObject) {
        this(jSONObject.optString("packId"), false);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("stickers");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                String str = this.mId;
                Sticker sticker = new Sticker();
                Uri uri = Uri.parse(jSONObjectOptJSONObject.optString("uri"));
                sticker.mUri = uri;
                sticker.mPackId = str;
                sticker.mName = uri.getLastPathSegment();
                if (!TextUtils.isEmpty(sticker.getName())) {
                    this.mStickerMap.put(sticker.getName(), sticker);
                }
            }
        }
        this.mNeedsUpdate = jSONObject.optBoolean("needsUpdate", false);
        this.mIsNew = jSONObject.optBoolean("new", false);
    }

    private String getPackDownloadKey() {
        return "pack_" + this.mId;
    }

    public String getPackId() {
        return this.mId;
    }

    public int getStickerSize() {
        return this.mStickerMap.size();
    }

    public final boolean needsDownload() {
        if (this.mStickerMap.size() == 0) {
            return true;
        }
        for (Sticker sticker : this.mStickerMap.values()) {
            sticker.getClass();
            OplusBitmojiHelper oplusBitmojiHelper = OplusBitmojiHelper.getInstance();
            String str = sticker.mPackId;
            if (!new File(new File(oplusBitmojiHelper.getRootFolder(), str), sticker.mName).exists()) {
                return true;
            }
        }
        return false;
    }

    public void setNeedsUpdate(boolean z) {
        this.mNeedsUpdate = z;
    }

    public final String toString() {
        return String.format("key: %s, size: %d, needsUpdate: %b, isNew: %b, needsDownload: %b", this.mId, Integer.valueOf(getStickerSize()), Boolean.valueOf(this.mNeedsUpdate), Boolean.valueOf(this.mIsNew), Boolean.valueOf(needsDownload()));
    }

    public final void writeToFile(Context context) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("packId", this.mId);
        JSONArray jSONArray = new JSONArray();
        for (Sticker sticker : this.mStickerMap.values()) {
            sticker.getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("uri", sticker.mUri.toString());
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("stickers", jSONArray);
        jSONObject.put("needsUpdate", this.mNeedsUpdate);
        jSONObject.put("new", this.mIsNew);
        context.getSharedPreferences("bitmoji_info_prefs", 0).edit().putString(getPackDownloadKey(), jSONObject.toString()).commit();
    }

    public Pack(String str, boolean z) {
        this.mId = str;
        this.mStickerMap = new HashMap();
        this.mNeedsUpdate = z;
        this.mIsNew = z;
    }
}
