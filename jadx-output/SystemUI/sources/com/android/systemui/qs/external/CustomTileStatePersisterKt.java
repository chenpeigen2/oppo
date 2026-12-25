package com.android.systemui.qs.external;

import android.service.quicksettings.Tile;
import com.android.internal.annotations.VisibleForTesting;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class CustomTileStatePersisterKt {
    private static final String CONTENT_DESCRIPTION = "content_description";
    private static final String LABEL = "label";
    private static final String STATE = "state";
    private static final String STATE_DESCRIPTION = "state_description";
    private static final String SUBTITLE = "subtitle";

    @VisibleForTesting
    public static final Tile readTileFromString(String str) {
        JSONObject jSONObject = new JSONObject(str);
        Tile tile = new Tile();
        tile.setState(jSONObject.getInt("state"));
        tile.setLabel(jSONObject.has(LABEL) ? jSONObject.getString(LABEL) : null);
        tile.setSubtitle(jSONObject.has(SUBTITLE) ? jSONObject.getString(SUBTITLE) : null);
        tile.setContentDescription(jSONObject.has(CONTENT_DESCRIPTION) ? jSONObject.getString(CONTENT_DESCRIPTION) : null);
        tile.setStateDescription(jSONObject.has(STATE_DESCRIPTION) ? jSONObject.getString(STATE_DESCRIPTION) : null);
        return tile;
    }

    @VisibleForTesting
    public static final String writeToString(Tile tile) {
        return new JSONObject().put("state", tile.getState()).put(LABEL, tile.getCustomLabel()).put(SUBTITLE, tile.getSubtitle()).put(CONTENT_DESCRIPTION, tile.getContentDescription()).put(STATE_DESCRIPTION, tile.getStateDescription()).toString();
    }
}
