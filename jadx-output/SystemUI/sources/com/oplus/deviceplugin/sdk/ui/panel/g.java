package com.oplus.deviceplugin.sdk.ui.panel;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.entity.PanelInfo;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class g extends SuspendLambda implements Function2 {
    public final /* synthetic */ h a;
    public final /* synthetic */ PanelInfo b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, PanelInfo panelInfo, boolean z, Continuation continuation) {
        super(2, continuation);
        this.a = hVar;
        this.b = panelInfo;
        this.c = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.a, this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        h hVar;
        int iIntValue;
        Integer systemUIColor;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        h hVar2 = this.a;
        hVar2.b(PluginUtils.safeGetSettingsSystemIntForUser(hVar2.d.b, CommonSettingsValueProxy.KEY_QS_PERSONALITY_SHAPE_TYPE, 2));
        h hVar3 = this.a;
        hVar3.n.setTextColor(PlatformUtils.getAttrColor(hVar3.b, R.attr.couiColorPrimaryNeutral));
        this.a.o.setColorFilter((ColorFilter) null);
        h hVar4 = this.a;
        hVar4.o.setImageDrawable(PlatformUtils.getDrawable(hVar4.b, R.drawable.ic_my_device_arrow));
        if (this.a.v && (systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 1.0f)) != null) {
            h hVar5 = this.a;
            int iIntValue2 = systemUIColor.intValue();
            hVar5.n.setTextColor(iIntValue2);
            hVar5.o.setColorFilter(iIntValue2);
        }
        int i = f.a[this.b.getPanelState().ordinal()];
        if (i == 1) {
            this.a.i.setVisibility(8);
            this.a.j.setVisibility(8);
        } else if (i == 2) {
            this.a.i.setVisibility(8);
            h.a(this.a);
            this.a.j.setVisibility(0);
            this.a.l.setVisibility(8);
            this.a.p.setVisibility(8);
            this.a.k.setVisibility(0);
            h hVar6 = this.a;
            hVar6.k.setImageDrawable(PlatformUtils.getDrawable(hVar6.b, R.drawable.ic_add_device));
            h hVar7 = this.a;
            TextView textView = hVar7.m;
            textView.setText(hVar7.b.getString(R.string.device_plugin_add_device));
            textView.setTextColor(PlatformUtils.getAttrColor(hVar7.b, R.attr.couiColorHintNeutral));
            if (this.a.v) {
                Integer systemUIColor2 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 1.0f);
                if (systemUIColor2 != null) {
                    this.a.k.setColorFilter(systemUIColor2.intValue());
                }
                Integer systemUIColor3 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 1.0f);
                if (systemUIColor3 != null) {
                    hVar = this.a;
                    iIntValue = systemUIColor3.intValue();
                    hVar.m.setTextColor(iIntValue);
                }
            }
        } else if (i == 3) {
            this.a.i.setVisibility(8);
            h.a(this.a);
            this.a.j.setVisibility(0);
            this.a.k.setVisibility(0);
            this.a.p.setVisibility(8);
            h hVar8 = this.a;
            hVar8.k.setImageDrawable(PlatformUtils.getDrawable(hVar8.b, R.drawable.ic_home));
            this.a.l.setVisibility(8);
            String string = this.a.b.getString(R.string.device_space);
            h hVar9 = this.a;
            TextView textView2 = hVar9.m;
            textView2.setText(hVar9.b.getString(R.string.device_plugin_enter_home_page, string));
            textView2.setTextColor(PlatformUtils.getAttrColor(hVar9.b, R.attr.couiColorHintNeutral));
            if (this.a.v) {
                Integer systemUIColor4 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 1.0f);
                if (systemUIColor4 != null) {
                    this.a.k.setColorFilter(systemUIColor4.intValue());
                }
                h hVar10 = this.a;
                hVar10.k.setImageDrawable(PlatformUtils.getDrawable(hVar10.b, R.drawable.ic_add_device));
                Integer systemUIColor5 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 1.0f);
                if (systemUIColor5 != null) {
                    hVar = this.a;
                    iIntValue = systemUIColor5.intValue();
                    hVar.m.setTextColor(iIntValue);
                }
            }
        } else if (i == 4) {
            this.a.i.setVisibility(8);
            h.a(this.a);
            this.a.j.setVisibility(0);
            this.a.l.setVisibility(8);
            this.a.k.setVisibility(8);
            h hVar11 = this.a;
            hVar11.q.setImageDrawable(PlatformUtils.getDrawable(hVar11.b, R.drawable.classic_no_device_pad));
            h hVar12 = this.a;
            hVar12.r.setImageDrawable(PlatformUtils.getDrawable(hVar12.b, R.drawable.classic_no_device_headset));
            h hVar13 = this.a;
            hVar13.s.setImageDrawable(PlatformUtils.getDrawable(hVar13.b, R.drawable.classic_no_device_notebook));
            this.a.p.setVisibility(0);
            h hVar14 = this.a;
            TextView textView3 = hVar14.m;
            textView3.setText(hVar14.b.getString(R.string.click_use));
            textView3.setTextColor(PlatformUtils.getAttrColor(hVar14.b, R.attr.couiColorHintNeutral));
            if (this.a.v) {
                Integer systemUIColor6 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 1.0f);
                if (systemUIColor6 != null) {
                    h hVar15 = this.a;
                    int iIntValue3 = systemUIColor6.intValue();
                    hVar15.k.setColorFilter(iIntValue3);
                    hVar15.q.setColorFilter(iIntValue3);
                    hVar15.r.setColorFilter(iIntValue3);
                    hVar15.s.setColorFilter(iIntValue3);
                }
                h hVar16 = this.a;
                hVar16.k.setImageDrawable(PlatformUtils.getDrawable(hVar16.b, R.drawable.ic_add_device));
                Integer systemUIColor7 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 1.0f);
                if (systemUIColor7 != null) {
                    hVar = this.a;
                    iIntValue = systemUIColor7.intValue();
                    hVar.m.setTextColor(iIntValue);
                }
            }
        } else if (i == 5) {
            this.a.p.setVisibility(8);
            this.a.j.setVisibility(8);
            this.a.i.setVisibility(0);
            boolean z = this.c;
            h hVar17 = this.a;
            if (z) {
                com.oplus.deviceplugin.sdk.ui.adapter.j jVar = hVar17.e;
                List<PanelDevice> panelDevices = this.b.getPanelDevices();
                jVar.f.clear();
                jVar.f.addAll(panelDevices);
                jVar.notifyDataSetChanged();
                PluginLog.INSTANCE.i("PanelDeviceAdapter", "refreshAll: size=" + panelDevices.size());
            } else {
                hVar17.e.b(this.b.getPanelDevices());
            }
        }
        return Unit.INSTANCE;
    }
}
