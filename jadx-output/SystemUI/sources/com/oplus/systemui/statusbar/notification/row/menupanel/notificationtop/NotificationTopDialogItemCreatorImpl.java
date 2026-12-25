package com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop;

import android.graphics.drawable.Drawable;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationTopDialogItemCreatorImpl implements NotificationTopDialogItemCreator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationTopDialogItemCreatorImpl";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DialogItem {
        private final Drawable itemIcon;
        private final String itemPkgName;
        private final String itemTitle;

        public DialogItem(String str, Drawable drawable, String str2) {
            this.itemPkgName = str;
            this.itemIcon = drawable;
            this.itemTitle = str2;
        }

        public final String component1() {
            return this.itemPkgName;
        }

        public final Drawable component2() {
            return this.itemIcon;
        }

        public final String component3() {
            return this.itemTitle;
        }

        public final DialogItem copy(String str, Drawable drawable, String str2) {
            return new DialogItem(str, drawable, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DialogItem)) {
                return false;
            }
            DialogItem dialogItem = (DialogItem) obj;
            return Intrinsics.areEqual(this.itemPkgName, dialogItem.itemPkgName) && Intrinsics.areEqual(this.itemIcon, dialogItem.itemIcon) && Intrinsics.areEqual(this.itemTitle, dialogItem.itemTitle);
        }

        public final Drawable getItemIcon() {
            return this.itemIcon;
        }

        public final String getItemPkgName() {
            return this.itemPkgName;
        }

        public final String getItemTitle() {
            return this.itemTitle;
        }

        public final int hashCode() {
            String str = this.itemPkgName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Drawable drawable = this.itemIcon;
            int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
            String str2 = this.itemTitle;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            String str = this.itemPkgName;
            Drawable drawable = this.itemIcon;
            String str2 = this.itemTitle;
            StringBuilder sb = new StringBuilder("DialogItem(itemPkgName=");
            sb.append(str);
            sb.append(", itemIcon=");
            sb.append(drawable);
            sb.append(", itemTitle=");
            return DebugInfo$$ExternalSyntheticOutline0.m(sb, str2, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogItemCreatorImpl$createDialogItems$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationTopDialogItemCreatorImpl.this.createDialogItems(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.List] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0197 -> B:14:0x0096). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x029c -> B:70:0x02b1). Please report as a decompilation issue!!! */
    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogItemCreator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createDialogItems(android.content.Context r25, java.util.List<java.lang.String> r26, java.lang.Integer r27, kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopDialogItemCreatorImpl.createDialogItems(android.content.Context, java.util.List, java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
