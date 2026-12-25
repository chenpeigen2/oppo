package com.android.systemui.screenshot.message;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.screenshot.data.repository.ProfileTypeRepository;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ProfileMessageController {
    public static final Companion Companion = new Companion();
    public static final String TAG = "PrivateProfileMessageCtrl";
    private final ProfileFirstRunFileResources fileResources;
    private final ProfileFirstRunSettings firstRunSettings;
    private final PackageLabelIconProvider packageLabelIconProvider;
    private final ProfileTypeRepository profileTypes;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FirstRunProfile {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FirstRunProfile[] $VALUES;
        public static final FirstRunProfile PRIVATE;
        public static final FirstRunProfile WORK;

        static {
            FirstRunProfile firstRunProfile = new FirstRunProfile("WORK", 0);
            WORK = firstRunProfile;
            FirstRunProfile firstRunProfile2 = new FirstRunProfile("PRIVATE", 1);
            PRIVATE = firstRunProfile2;
            FirstRunProfile[] firstRunProfileArr = {firstRunProfile, firstRunProfile2};
            $VALUES = firstRunProfileArr;
            $ENTRIES = EnumEntriesKt.enumEntries(firstRunProfileArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static FirstRunProfile valueOf(String str) {
            return (FirstRunProfile) Enum.valueOf(FirstRunProfile.class, str);
        }

        public static FirstRunProfile[] values() {
            return (FirstRunProfile[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ProfileFirstRunData {
        private final LabeledIcon labeledIcon;
        private final FirstRunProfile profileType;

        public ProfileFirstRunData(LabeledIcon labeledIcon, FirstRunProfile firstRunProfile) {
            this.labeledIcon = labeledIcon;
            this.profileType = firstRunProfile;
        }

        public final LabeledIcon component1() {
            return this.labeledIcon;
        }

        public final FirstRunProfile component2() {
            return this.profileType;
        }

        public final ProfileFirstRunData copy(LabeledIcon labeledIcon, FirstRunProfile firstRunProfile) {
            return new ProfileFirstRunData(labeledIcon, firstRunProfile);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProfileFirstRunData)) {
                return false;
            }
            ProfileFirstRunData profileFirstRunData = (ProfileFirstRunData) obj;
            return Intrinsics.areEqual(this.labeledIcon, profileFirstRunData.labeledIcon) && this.profileType == profileFirstRunData.profileType;
        }

        public final LabeledIcon getLabeledIcon() {
            return this.labeledIcon;
        }

        public final FirstRunProfile getProfileType() {
            return this.profileType;
        }

        public final int hashCode() {
            return this.profileType.hashCode() + (this.labeledIcon.hashCode() * 31);
        }

        public String toString() {
            return "ProfileFirstRunData(labeledIcon=" + this.labeledIcon + ", profileType=" + this.profileType + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.message.ProfileMessageController$bindView$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ Function0 $animateOut;
        public /* synthetic */ ProfileFirstRunData $data;
        public /* synthetic */ ProfileMessageController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$animateOut.invoke();
            this.this$0.firstRunSettings.onMessageDismissed(this.$data.getProfileType());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.message.ProfileMessageController$onScreenshotTaken$1, reason: invalid class name and case insensitive filesystem */
    final class C15751 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C15751(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfileMessageController.this.onScreenshotTaken(null, this);
        }
    }

    public ProfileMessageController(PackageLabelIconProvider packageLabelIconProvider, ProfileFirstRunFileResources profileFirstRunFileResources, ProfileFirstRunSettings profileFirstRunSettings, ProfileTypeRepository profileTypeRepository) {
        this.packageLabelIconProvider = packageLabelIconProvider;
        this.fileResources = profileFirstRunFileResources;
        this.firstRunSettings = profileFirstRunSettings;
        this.profileTypes = profileTypeRepository;
    }

    public final void bindView(ViewGroup viewGroup, ProfileFirstRunData profileFirstRunData, Function0 function0) {
        int i;
        if (profileFirstRunData.getLabeledIcon().getBadgedIcon() != null) {
            ((ImageView) viewGroup.requireViewById(R.id.screenshot_message_icon)).setImageDrawable(profileFirstRunData.getLabeledIcon().getBadgedIcon());
        }
        TextView textView = (TextView) viewGroup.requireViewById(R.id.screenshot_message_content);
        Context context = viewGroup.getContext();
        int iOrdinal = profileFirstRunData.getProfileType().ordinal();
        if (iOrdinal == 0) {
            i = R.string.screenshot_work_profile_notification;
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            i = R.string.screenshot_private_profile_notification;
        }
        textView.setText(context.getString(i, profileFirstRunData.getLabeledIcon().getLabel()));
        View viewRequireViewById = viewGroup.requireViewById(R.id.message_dismiss_button);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$animateOut = function0;
        anonymousClass1.this$0 = this;
        anonymousClass1.$data = profileFirstRunData;
        VarHandle.storeStoreFence();
        viewRequireViewById.setOnClickListener(anonymousClass1);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onScreenshotTaken(android.os.UserHandle r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.message.ProfileMessageController.onScreenshotTaken(android.os.UserHandle, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
