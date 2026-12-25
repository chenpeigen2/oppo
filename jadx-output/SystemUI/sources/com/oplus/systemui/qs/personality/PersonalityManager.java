package com.oplus.systemui.qs.personality;

import android.content.Context;
import android.graphics.Path;
import android.graphics.drawable.shapes.PathShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.PathParser;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.qs.personality.OnPersonalityChangeListener;
import com.android.systemui.qs.personality.PersonalityManagerEx;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.observer.PersonalityObserver;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PersonalityManager extends PersonalityManagerEx {
    public final int mDefaultShapeType;
    private final WeakHashMap<OnPersonalityChangeListener, Object> mListenerList;
    private final SparseArray<Path> mShapeCache;
    private final SparseIntArray mShapeTypeDataMap;
    private final SparseIntArray mShapeTypeDataMapForHighlight;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.personality.PersonalityManager$1, reason: invalid class name */
    public final class AnonymousClass1 implements IObserverListener {
        public /* synthetic */ PersonalityManager this$0;

        @Override // com.oplusos.systemui.common.observer.IObserverListener
        public final void onChange(boolean z) {
            int shapeType = PersonalityObserver.Companion.getInstance().getShapeType();
            LogUtil.i$default(LogUtil.TAG_QS, PersonalityManagerEx.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(shapeType, "observe shape type changed:"), null, 8);
            this.this$0.notifyListener(shapeType);
        }
    }

    public PersonalityManager(Context context) {
        super(context);
        this.mDefaultShapeType = 2;
        this.mListenerList = new WeakHashMap<>();
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.mShapeTypeDataMap = sparseIntArray;
        this.mShapeCache = new SparseArray<>();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        this.mShapeTypeDataMapForHighlight = sparseIntArray2;
        sparseIntArray.put(1, R.string.quick_settings_shape_type_round_rectangle);
        sparseIntArray.put(0, R.string.quick_settings_shape_type_square);
        sparseIntArray.put(2, R.string.quick_settings_shape_type_circle);
        sparseIntArray.put(3, R.string.quick_settings_shape_type_polygon);
        sparseIntArray.put(4, R.string.quick_settings_shape_type_semicircle);
        sparseIntArray.put(5, R.string.quick_settings_shape_type_flower);
        sparseIntArray2.put(0, R.dimen.qs_hl_tile_corner_radius_square);
        sparseIntArray2.put(1, R.dimen.qs_hl_tile_corner_radius_round_rect);
        sparseIntArray2.put(2, R.dimen.qs_hl_tile_corner_radius_circle);
        sparseIntArray2.put(3, R.dimen.qs_hl_tile_corner_radius_circle);
        sparseIntArray2.put(4, R.dimen.qs_hl_tile_corner_radius_semicircle);
        sparseIntArray2.put(5, R.dimen.qs_hl_tile_corner_radius_square);
        PersonalityObserver.Companion companion = PersonalityObserver.Companion;
        companion.getInstance().registerForUserSwitch(context, -1, false);
        PersonalityObserver companion2 = companion.getInstance();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        companion2.addListener(anonymousClass1);
    }

    @Override // com.android.systemui.qs.personality.PersonalityManagerEx
    public void addListener(OnPersonalityChangeListener onPersonalityChangeListener) {
        this.mListenerList.put(onPersonalityChangeListener, PersonalityManagerEx.Companion.getCONTENT());
    }

    @Override // com.android.systemui.qs.personality.PersonalityManagerEx
    public String getCurrentPathRes(Context context) {
        return context.getString(this.mShapeTypeDataMap.get(getLastShapeType()));
    }

    @Override // com.android.systemui.qs.personality.PersonalityManagerEx
    public float getHighlightRadius(Context context) {
        FlavorTwoFeatureOption.INSTANCE.getClass();
        return (FlavorTwoFeatureOption.isFlavorTwoDeviceExp() && getLastShapeType() == 2) ? context.getResources().getDimension(R.dimen.qs_hl_tile_corner_radius_circle_oneplus) : getShapeRadius(context);
    }

    @Override // com.android.systemui.qs.personality.PersonalityManagerEx
    public PathShape getLastShape(Context context) {
        Path path;
        int lastShapeType = getLastShapeType();
        if (this.mShapeCache.indexOfKey(lastShapeType) >= 0) {
            path = this.mShapeCache.get(lastShapeType);
        } else {
            Path pathCreatePathFromPathData = PathParser.createPathFromPathData(context.getString(this.mShapeTypeDataMap.get(lastShapeType)));
            this.mShapeCache.put(lastShapeType, pathCreatePathFromPathData);
            path = pathCreatePathFromPathData;
        }
        return new PathShape(path, 132.0f, 132.0f);
    }

    @Override // com.android.systemui.qs.personality.PersonalityManagerEx
    public int getLastShapeType() {
        return PersonalityObserver.Companion.getInstance().getShapeType();
    }

    @Override // com.android.systemui.qs.personality.PersonalityManagerEx
    public float getMediaPanelRadius(Context context) {
        return getShapeRadius(context);
    }

    @Override // com.android.systemui.qs.personality.PersonalityManagerEx
    public Shape getShapeForHighlightTile(Context context) {
        float shapeRadius = getShapeRadius(context);
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = shapeRadius;
        }
        return new RoundRectShape(fArr, null, null);
    }

    @Override // com.android.systemui.qs.personality.PersonalityManagerEx
    public float getShapeRadius(Context context) {
        return context.getResources().getDimension(this.mShapeTypeDataMapForHighlight.get(getLastShapeType()));
    }

    public final void notifyListener(int i) {
        Iterator<Map.Entry<OnPersonalityChangeListener, Object>> it = this.mListenerList.entrySet().iterator();
        while (it.hasNext()) {
            OnPersonalityChangeListener key = it.next().getKey();
            if (key != null) {
                key.onShapeChanged(i);
            }
        }
    }

    @Override // com.android.systemui.qs.personality.PersonalityManagerEx
    public void removeListener(OnPersonalityChangeListener onPersonalityChangeListener) {
        this.mListenerList.remove(onPersonalityChangeListener);
    }

    @Override // com.android.systemui.qs.personality.PersonalityManagerEx
    public void reset(Context context) {
        CommonSettingsValueProxy.Companion.setQSShapeType(context, this.mDefaultShapeType);
    }
}
