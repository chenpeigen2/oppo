package com.oplus.deviceplugin.sdk.ui.view.battery;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.R;
import com.oplus.deviceplugin.sdk.R$styleable;
import com.oplus.deviceplugin.sdk.entity.BatteryInfo;
import com.oplus.deviceplugin.sdk.entity.BatteryType;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CompositeBatteryView extends ConstraintLayout {
    public final Flow a;
    public final SingleBatteryView b;
    public final SingleHeadSetBatteryView c;
    public final SingleHeadSetBatteryView d;
    public final SingleHeadSetBatteryView e;
    public final SingleHeadSetBatteryView f;
    public final boolean g;

    public CompositeBatteryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View.inflate(getContext(), R.layout.battery_composite_layout, this);
        this.a = (Flow) findViewById(R.id.flow);
        this.b = (SingleBatteryView) findViewById(R.id.single_battery_view);
        this.c = (SingleHeadSetBatteryView) findViewById(R.id.left_battery_view);
        this.d = (SingleHeadSetBatteryView) findViewById(R.id.right_battery_view);
        this.e = (SingleHeadSetBatteryView) findViewById(R.id.binaural_battery_view);
        this.f = (SingleHeadSetBatteryView) findViewById(R.id.box_battery_view);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CompositeBatteryView);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, context.getResources().getDimensionPixelSize(R.dimen.dp_4));
        this.g = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        setBatterySpaceWidth(dimensionPixelSize);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        PluginLog.INSTANCE.i("CompositeBatteryView", "onConfigurationChanged   ");
    }

    public void setBatteryAlign(String str) {
        PluginLog.INSTANCE.d("CompositeBatteryView", "not impl");
    }

    public void setBatterySpaceWidth(int i) {
        if (i > 0) {
            this.a.setHorizontalGap(i);
            this.a.setHorizontalStyle(2);
        }
    }

    public void setupBattery(List<BatteryInfo> list) throws Resources.NotFoundException {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        PluginLog.INSTANCE.i("CompositeBatteryView", "setupBattery   " + PlatformUtils.isGlobalThemeApplied(getContext().getResources()));
        SingleBatteryView singleBatteryView = this.b;
        Iterator<T> it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((BatteryInfo) next).getBatteryType() == BatteryType.SINGLE) {
                    break;
                }
            }
        }
        singleBatteryView.setBattery((BatteryInfo) next);
        SingleHeadSetBatteryView singleHeadSetBatteryView = this.c;
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it2.next();
                if (((BatteryInfo) next2).getBatteryType() == BatteryType.LEFT) {
                    break;
                }
            }
        }
        singleHeadSetBatteryView.a((BatteryInfo) next2, R.drawable.ear_left);
        SingleHeadSetBatteryView singleHeadSetBatteryView2 = this.d;
        Iterator<T> it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            } else {
                next3 = it3.next();
                if (((BatteryInfo) next3).getBatteryType() == BatteryType.RIGHT) {
                    break;
                }
            }
        }
        singleHeadSetBatteryView2.a((BatteryInfo) next3, R.drawable.ear_right);
        SingleHeadSetBatteryView singleHeadSetBatteryView3 = this.e;
        Iterator<T> it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next4 = null;
                break;
            } else {
                next4 = it4.next();
                if (((BatteryInfo) next4).getBatteryType() == BatteryType.BINAURAL) {
                    break;
                }
            }
        }
        singleHeadSetBatteryView3.a((BatteryInfo) next4, R.drawable.ear_binaural_lr);
        SingleHeadSetBatteryView singleHeadSetBatteryView4 = this.f;
        Iterator<T> it5 = list.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next5 = it5.next();
            if (((BatteryInfo) next5).getBatteryType() == BatteryType.BOX) {
                obj = next5;
                break;
            }
        }
        singleHeadSetBatteryView4.a((BatteryInfo) obj, R.drawable.ear_box);
    }

    public CompositeBatteryView(Context context) {
        super(context);
        View.inflate(getContext(), R.layout.battery_composite_layout, this);
        this.a = (Flow) findViewById(R.id.flow);
        this.b = (SingleBatteryView) findViewById(R.id.single_battery_view);
        this.c = (SingleHeadSetBatteryView) findViewById(R.id.left_battery_view);
        this.d = (SingleHeadSetBatteryView) findViewById(R.id.right_battery_view);
        this.e = (SingleHeadSetBatteryView) findViewById(R.id.binaural_battery_view);
        this.f = (SingleHeadSetBatteryView) findViewById(R.id.box_battery_view);
    }
}
