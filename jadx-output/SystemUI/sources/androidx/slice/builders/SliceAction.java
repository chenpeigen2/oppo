package androidx.slice.builders;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.ObjectsCompat;
import androidx.slice.Slice;
import androidx.slice.core.SliceActionImpl;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliceAction implements androidx.slice.core.SliceAction {
    public SliceActionImpl mSliceAction;

    public final Slice buildSlice(Slice.Builder builder) {
        SliceActionImpl sliceActionImpl = this.mSliceAction;
        ObjectsCompat.requireNonNull(sliceActionImpl.mAction, "Action must be non-null");
        builder.addHints("shortcut");
        builder.addAction(sliceActionImpl.mAction, sliceActionImpl.buildSliceContent(builder).build(), sliceActionImpl.getSubtype());
        return builder.build();
    }

    @Override // androidx.slice.core.SliceAction
    public PendingIntent getAction() {
        return this.mSliceAction.getAction();
    }

    @Override // androidx.slice.core.SliceAction
    public CharSequence getContentDescription() {
        return this.mSliceAction.getContentDescription();
    }

    @Override // androidx.slice.core.SliceAction
    public IconCompat getIcon() {
        return this.mSliceAction.getIcon();
    }

    @Override // androidx.slice.core.SliceAction
    public int getImageMode() {
        return this.mSliceAction.getImageMode();
    }

    public SliceActionImpl getImpl() {
        return this.mSliceAction;
    }

    @Override // androidx.slice.core.SliceAction
    public String getKey() {
        return this.mSliceAction.getKey();
    }

    @Override // androidx.slice.core.SliceAction
    public int getPriority() {
        return this.mSliceAction.getPriority();
    }

    @Override // androidx.slice.core.SliceAction
    public CharSequence getTitle() {
        return this.mSliceAction.getTitle();
    }

    @Override // androidx.slice.core.SliceAction
    public final boolean isToggle() {
        return this.mSliceAction.isToggle();
    }

    @Override // androidx.slice.core.SliceAction
    public SliceAction setChecked(boolean z) {
        this.mSliceAction.setChecked(z);
        return this;
    }

    @Override // androidx.slice.core.SliceAction
    public androidx.slice.core.SliceAction setContentDescription(CharSequence charSequence) {
        this.mSliceAction.setContentDescription(charSequence);
        return this;
    }

    @Override // androidx.slice.core.SliceAction
    public SliceAction setKey(String str) {
        this.mSliceAction.setKey(str);
        return this;
    }

    public void setPrimaryAction(Slice.Builder builder) {
        SliceActionImpl sliceActionImpl = this.mSliceAction;
        PendingIntent action = sliceActionImpl.getAction();
        Slice.Builder builderBuildSliceContent = sliceActionImpl.buildSliceContent(builder);
        builderBuildSliceContent.addHints("shortcut", ItemInfo.KEY_TITLE);
        builder.addAction(action, builderBuildSliceContent.build(), sliceActionImpl.getSubtype());
    }

    @Override // androidx.slice.core.SliceAction
    public SliceAction setPriority(int i) {
        this.mSliceAction.setPriority(i);
        return this;
    }
}
