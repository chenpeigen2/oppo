package com.android.systemui.statusbar.chips.mediaprojection.domain.model;

import com.android.systemui.mediaprojection.data.model.MediaProjectionState;
import com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel;
import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ProjectionChipModel {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ContentType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ContentType[] $VALUES;
        public static final ContentType Audio;
        public static final ContentType Screen;

        static {
            ContentType contentType = new ContentType("Screen", 0);
            Screen = contentType;
            ContentType contentType2 = new ContentType("Audio", 1);
            Audio = contentType2;
            ContentType[] contentTypeArr = {contentType, contentType2};
            $VALUES = contentTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(contentTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ContentType valueOf(String str) {
            return (ContentType) Enum.valueOf(ContentType.class, str);
        }

        public static ContentType[] values() {
            return (ContentType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotProjecting extends ProjectionChipModel {
        public static final NotProjecting INSTANCE = new NotProjecting();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NotProjecting);
        }

        public final int hashCode() {
            return 1648514747;
        }

        public String toString() {
            return "NotProjecting";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Projecting extends ProjectionChipModel {
        private final ContentType contentType;
        private final MediaProjectionState.Projecting projectionState;
        private final Receiver receiver;

        public Projecting(Receiver receiver, ContentType contentType, MediaProjectionState.Projecting projecting) {
            this.receiver = receiver;
            this.contentType = contentType;
            this.projectionState = projecting;
        }

        public final Receiver component1() {
            return this.receiver;
        }

        public final ContentType component2() {
            return this.contentType;
        }

        public final MediaProjectionState.Projecting component3() {
            return this.projectionState;
        }

        public final Projecting copy(Receiver receiver, ContentType contentType, MediaProjectionState.Projecting projecting) {
            return new Projecting(receiver, contentType, projecting);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Projecting)) {
                return false;
            }
            Projecting projecting = (Projecting) obj;
            return this.receiver == projecting.receiver && this.contentType == projecting.contentType && Intrinsics.areEqual(this.projectionState, projecting.projectionState);
        }

        public final ContentType getContentType() {
            return this.contentType;
        }

        public final MediaProjectionState.Projecting getProjectionState() {
            return this.projectionState;
        }

        public final Receiver getReceiver() {
            return this.receiver;
        }

        public final int hashCode() {
            return this.projectionState.hashCode() + ((this.contentType.hashCode() + (this.receiver.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "Projecting(receiver=" + this.receiver + ", contentType=" + this.contentType + ", projectionState=" + this.projectionState + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Receiver {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Receiver[] $VALUES;
        public static final Receiver CastToOtherDevice;
        public static final Receiver ShareToApp;

        static {
            Receiver receiver = new Receiver(ShareToAppChipViewModel.KEY, 0);
            ShareToApp = receiver;
            Receiver receiver2 = new Receiver(CastToOtherDeviceChipViewModel.KEY, 1);
            CastToOtherDevice = receiver2;
            Receiver[] receiverArr = {receiver, receiver2};
            $VALUES = receiverArr;
            $ENTRIES = EnumEntriesKt.enumEntries(receiverArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Receiver valueOf(String str) {
            return (Receiver) Enum.valueOf(Receiver.class, str);
        }

        public static Receiver[] values() {
            return (Receiver[]) $VALUES.clone();
        }
    }
}
