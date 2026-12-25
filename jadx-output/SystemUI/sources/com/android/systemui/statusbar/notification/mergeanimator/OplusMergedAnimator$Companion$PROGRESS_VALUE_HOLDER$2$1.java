package com.android.systemui.statusbar.notification.mergeanimator;

import android.util.Log;
import android.view.View;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.OplusPhysicsProperty;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimatorKt;
import com.android.systemui.statusbar.notification.OplusPropertyData;
import com.android.systemui.statusbar.notification.mergeanimator.OplusMergedAnimator;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusMergedAnimator$Companion$PROGRESS_VALUE_HOLDER$2$1 extends FloatPropertyCompat {
    public Lazy equalsFinalValueSet$delegate;

    private final ArraySet getEqualsFinalValueSet() {
        return (ArraySet) this.equalsFinalValueSet$delegate.getValue();
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final float getValue(Object obj) {
        OplusMergedAnimator oplusMergedAnimator = (OplusMergedAnimator) obj;
        if (oplusMergedAnimator != null) {
            return oplusMergedAnimator.currProgress;
        }
        return 0.0f;
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final void setValue(Object obj, float f) {
        Iterator it;
        OplusMergedAnimator oplusMergedAnimator = (OplusMergedAnimator) obj;
        if (oplusMergedAnimator != null) {
            if (OplusMergedAnimator.Companion.getDEBUG() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusMergedAnimator-->".concat("[setValue] " + oplusMergedAnimator + ", progress=" + f));
            }
            oplusMergedAnimator.currProgress = f;
            Iterator it2 = ((ArrayMap.EntrySet) oplusMergedAnimator.getAttachedProperties().entrySet()).iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                OplusPhysicsProperty oplusPhysicsProperty = (OplusPhysicsProperty) entry.getKey();
                ArraySet<View> arraySet = (ArraySet) entry.getValue();
                arraySet.getClass();
                for (View view : arraySet) {
                    OplusPropertyData propertyData = OplusPhysicsPropertyAnimatorKt.getPropertyData(view, oplusPhysicsProperty.getTag());
                    if (propertyData != null) {
                        float f2 = oplusMergedAnimator.endValue;
                        float f3 = oplusMergedAnimator.startValue;
                        propertyData.setOffset((propertyData.getFinalValue() - propertyData.getStartValue()) * ((f2 == f3 ? 1.0f : (oplusMergedAnimator.currProgress - f3) / (f2 - f3)) - 1.0f));
                        OplusMergedAnimator.Companion companion = OplusMergedAnimator.Companion;
                        int tag = oplusPhysicsProperty.getTag();
                        float offset = propertyData.getOffset();
                        companion.getClass();
                        if ((tag == R.id.translation_y_animator_tag || tag == R.id.height_animator_tag) && ((int) offset) == 0) {
                            getEqualsFinalValueSet().add(view);
                            propertyData.setMergedAnimator(null);
                            propertyData.setOffset(0.0f);
                        }
                        if (companion.getDEBUG() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            String strSimpleNameAndHash = OplusPhysicsPropertyAnimatorKt.simpleNameAndHash(view);
                            String name = oplusPhysicsProperty.getProperty().getName();
                            float finalValue = propertyData.getFinalValue() + propertyData.getOffset();
                            float startValue = propertyData.getStartValue();
                            float finalValue2 = propertyData.getFinalValue();
                            it = it2;
                            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("[setValue] ", strSimpleNameAndHash, " ", name, " ");
                            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, finalValue, ", [", startValue, ", ");
                            sbM.append(finalValue2);
                            sbM.append("]");
                            Log.d("SystemUi--Notification", "OplusMergedAnimator-->".concat(sbM.toString()));
                        } else {
                            it = it2;
                        }
                        oplusPhysicsProperty.getProperty().set(view, Float.valueOf(propertyData.getFinalValue() + propertyData.getOffset()));
                    } else {
                        it = it2;
                    }
                    it2 = it;
                }
                arraySet.removeAll(getEqualsFinalValueSet());
                getEqualsFinalValueSet().clear();
                it2 = it2;
            }
        }
    }
}
