package com.android.systemui.qs.personality;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.shapes.PathShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.PathParser;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class PersonalityManagerEx {
    public static final String TAG = "PersonalityManager";
    public static final Companion Companion = new Companion();
    private static final Object CONTENT = new Object();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Object getCONTENT() {
            return PersonalityManagerEx.CONTENT;
        }
    }

    public PersonalityManagerEx(Context context) {
    }

    public void addListener(OnPersonalityChangeListener onPersonalityChangeListener) {
    }

    public String getCurrentPathRes(Context context) {
        return context.getString(R.string.quick_settings_shape_type_circle);
    }

    public float getHighlightRadius(Context context) {
        return 0.0f;
    }

    public PathShape getLastShape(Context context) {
        return new PathShape(PathParser.createPathFromPathData(context.getString(R.string.quick_settings_shape_type_circle)), 132.0f, 132.0f);
    }

    public int getLastShapeType() {
        return 2;
    }

    public float getMediaPanelRadius(Context context) {
        return 0.0f;
    }

    public Shape getShapeForHighlightTile(Context context) throws Resources.NotFoundException {
        float dimension = context.getResources().getDimension(R.dimen.qs_hl_tile_corner_radius_circle);
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = dimension;
        }
        return new RoundRectShape(fArr, null, null);
    }

    public float getShapeRadius(Context context) {
        return 0.0f;
    }

    public void removeListener(OnPersonalityChangeListener onPersonalityChangeListener) {
    }

    public void reset(Context context) {
    }
}
