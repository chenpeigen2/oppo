package com.android.systemui.screencapture.record.largescreen.data.repository;

import android.net.Uri;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ParentUriRepository {
    Object getParentDirectoryUri(Uri uri, Continuation continuation);
}
