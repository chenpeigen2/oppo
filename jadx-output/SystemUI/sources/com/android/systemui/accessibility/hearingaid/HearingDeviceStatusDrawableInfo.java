package com.android.systemui.accessibility.hearingaid;

import android.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class HearingDeviceStatusDrawableInfo {
    public static final StatusDrawableInfo DRAWABLE_DEFAULT_INFO = new StatusDrawableInfo(R.drawable.ic_chooser_group_arrow, 0, 0);
    public static final StatusDrawableInfo DRAWABLE_DISCONNECTED_INFO = new StatusDrawableInfo(R.drawable.ic_chooser_pin_dialog, 0, R.string.kg_sim_pin_instructions);
    public static final StatusDrawableInfo DRAWABLE_CONNECTED_INFO = new StatusDrawableInfo(R.drawable.ic_chooser_group_arrow, R.drawable.ic_chooser_pin, R.string.kg_reordering_delete_drop_target_text);
    public static final StatusDrawableInfo DRAWABLE_ACTIVE_INFO = new StatusDrawableInfo(R.drawable.ic_chooser_group_arrow, R.drawable.ic_clear_holo_dark, R.string.kg_puk_enter_puk_hint);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StatusDrawableInfo extends Record {
        public final int baseDrawableId;
        public final int indicatorDrawableId;
        public final int stateDescriptionId;

        public StatusDrawableInfo(int i, int i2, int i3) {
            this.baseDrawableId = i;
            this.indicatorDrawableId = i2;
            this.stateDescriptionId = i3;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof StatusDrawableInfo)) {
                return false;
            }
            StatusDrawableInfo statusDrawableInfo = (StatusDrawableInfo) obj;
            return this.baseDrawableId == statusDrawableInfo.baseDrawableId && this.indicatorDrawableId == statusDrawableInfo.indicatorDrawableId && this.stateDescriptionId == statusDrawableInfo.stateDescriptionId;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            int i = this.baseDrawableId;
            return (((i * 31) + this.indicatorDrawableId) * 31) + this.stateDescriptionId;
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {Integer.valueOf(this.baseDrawableId), Integer.valueOf(this.indicatorDrawableId), Integer.valueOf(this.stateDescriptionId)};
            String[] strArrSplit = "baseDrawableId;indicatorDrawableId;stateDescriptionId".length() == 0 ? new String[0] : "baseDrawableId;indicatorDrawableId;stateDescriptionId".split(";");
            StringBuilder sb = new StringBuilder();
            sb.append(StatusDrawableInfo.class.getSimpleName());
            sb.append("[");
            for (int i = 0; i < strArrSplit.length; i++) {
                sb.append(strArrSplit[i]);
                sb.append("=");
                sb.append(objArr[i]);
                if (i != strArrSplit.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }
}
