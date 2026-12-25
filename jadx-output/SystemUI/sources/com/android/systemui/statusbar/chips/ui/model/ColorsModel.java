package com.android.systemui.statusbar.chips.ui.model;

import android.content.Context;
import android.content.res.ColorStateList;
import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ColorsModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultOngoingCallThemed implements ColorsModel {
        public static final DefaultOngoingCallThemed INSTANCE;
        public /* synthetic */ AccentThemed $$delegate_0;

        static {
            DefaultOngoingCallThemed defaultOngoingCallThemed = new DefaultOngoingCallThemed();
            defaultOngoingCallThemed.$$delegate_0 = AccentThemed.INSTANCE;
            VarHandle.storeStoreFence();
            INSTANCE = defaultOngoingCallThemed;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public ColorStateList background(Context context) {
            return ColorStateList.valueOf(context.getColor(R.color.ongoing_call_chip_bg_color));
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof DefaultOngoingCallThemed);
        }

        public final int hashCode() {
            return -919876684;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public Integer outline(Context context) {
            return (Integer) this.$$delegate_0.m6728outline(context);
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public int text(Context context) {
            return this.$$delegate_0.text(context);
        }

        public String toString() {
            return "DefaultOngoingCallThemed";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SystemThemed implements ColorsModel {
        public static final SystemThemed INSTANCE = new SystemThemed();

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public ColorStateList background(Context context) {
            return ColorStateList.valueOf(context.getColor(android.R.color.search_url_text_material_light));
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SystemThemed);
        }

        public final int hashCode() {
            return 1035981483;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public Integer outline(Context context) {
            return Integer.valueOf(context.getColor(android.R.color.primary_text_material_light));
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public int text(Context context) {
            return context.getColor(android.R.color.primary_text_holo_light);
        }

        public String toString() {
            return "SystemThemed";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SystemThemedWithOverride implements ColorsModel {
        private final Integer backgroundRes;
        private final Integer outlineRes;
        private final Integer textRes;

        public SystemThemedWithOverride(Integer num, Integer num2, Integer num3) {
            this.backgroundRes = num;
            this.textRes = num2;
            this.outlineRes = num3;
        }

        public static /* synthetic */ void getTextRes$annotations() {
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public ColorStateList background(Context context) {
            Integer num = this.backgroundRes;
            return num != null ? context.getColorStateList(num.intValue()) : SystemThemed.INSTANCE.background(context);
        }

        public final Integer component2() {
            return this.textRes;
        }

        public final SystemThemedWithOverride copy(Integer num, Integer num2, Integer num3) {
            return new SystemThemedWithOverride(num, num2, num3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SystemThemedWithOverride)) {
                return false;
            }
            SystemThemedWithOverride systemThemedWithOverride = (SystemThemedWithOverride) obj;
            return Intrinsics.areEqual(this.backgroundRes, systemThemedWithOverride.backgroundRes) && Intrinsics.areEqual(this.textRes, systemThemedWithOverride.textRes) && Intrinsics.areEqual(this.outlineRes, systemThemedWithOverride.outlineRes);
        }

        public final Integer getTextRes() {
            return this.textRes;
        }

        public final int hashCode() {
            Integer num = this.backgroundRes;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.textRes;
            int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.outlineRes;
            return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public Integer outline(Context context) {
            Integer num = this.outlineRes;
            return Integer.valueOf(num != null ? context.getColor(num.intValue()) : SystemThemed.INSTANCE.outline(context).intValue());
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public int text(Context context) {
            Integer num = this.textRes;
            int color = num != null ? context.getColor(num.intValue()) : SystemThemed.INSTANCE.text(context);
            return (this.textRes == null && this.backgroundRes == null) ? color : ContrastColorUtil.ensureContrast(color, background(context).getDefaultColor(), 4.5d);
        }

        public String toString() {
            return "SystemThemedWithOverride(backgroundRes=" + this.backgroundRes + ", textRes=" + this.textRes + ", outlineRes=" + this.outlineRes + ")";
        }
    }

    ColorStateList background(Context context);

    Integer outline(Context context);

    int text(Context context);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AccentThemed implements ColorsModel {
        public static final AccentThemed INSTANCE = new AccentThemed();

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public ColorStateList background(Context context) {
            return ColorStateList.valueOf(context.getColor(android.R.color.quaternary_device_default_settings));
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AccentThemed);
        }

        public final int hashCode() {
            return 204961030;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public final /* bridge */ /* synthetic */ Integer outline(Context context) {
            return (Integer) m6728outline(context);
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public int text(Context context) {
            return context.getColor(android.R.color.primary_text_disable_only_holo_dark);
        }

        public String toString() {
            return "AccentThemed";
        }

        /* renamed from: outline, reason: collision with other method in class */
        public Void m6728outline(Context context) {
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CastingColor implements ColorsModel {
        public static final CastingColor INSTANCE = new CastingColor();

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public ColorStateList background(Context context) {
            return ColorStateList.valueOf(context.getColor(R.color.casting_background));
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof CastingColor);
        }

        public final int hashCode() {
            return -1073291071;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public final /* bridge */ /* synthetic */ Integer outline(Context context) {
            return (Integer) m6729outline(context);
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public int text(Context context) {
            return context.getColor(android.R.color.white);
        }

        public String toString() {
            return "CastingColor";
        }

        /* renamed from: outline, reason: collision with other method in class */
        public Void m6729outline(Context context) {
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RecordingColor implements ColorsModel {
        public static final RecordingColor INSTANCE = new RecordingColor();

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public ColorStateList background(Context context) {
            return ColorStateList.valueOf(context.getColor(R.color.recording_background));
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RecordingColor);
        }

        public final int hashCode() {
            return -625398893;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public final /* bridge */ /* synthetic */ Integer outline(Context context) {
            return (Integer) m6730outline(context);
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public int text(Context context) {
            return context.getColor(android.R.color.white);
        }

        public String toString() {
            return "RecordingColor";
        }

        /* renamed from: outline, reason: collision with other method in class */
        public Void m6730outline(Context context) {
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SharingColor implements ColorsModel {
        public static final SharingColor INSTANCE = new SharingColor();

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public ColorStateList background(Context context) {
            return ColorStateList.valueOf(context.getColor(R.color.sharing_background));
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SharingColor);
        }

        public final int hashCode() {
            return -139507768;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public final /* bridge */ /* synthetic */ Integer outline(Context context) {
            return (Integer) m6731outline(context);
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public int text(Context context) {
            return context.getColor(android.R.color.white);
        }

        public String toString() {
            return "SharingColor";
        }

        /* renamed from: outline, reason: collision with other method in class */
        public Void m6731outline(Context context) {
            return null;
        }
    }
}
