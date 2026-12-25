package androidx.datastore.preferences.core;

import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class Preferences {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Key {
        private final String name;

        public Key(String str) {
            this.name = str;
        }

        public boolean equals(Object obj) {
            if (obj instanceof Key) {
                return Intrinsics.areEqual(this.name, ((Key) obj).name);
            }
            return false;
        }

        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.name.hashCode();
        }

        public final Pair to(Object obj) {
            return new Pair(this, obj);
        }

        public String toString() {
            return this.name;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Pair {
        private final Key key;
        public final Object value;

        public Pair(Key key, Object obj) {
            this.key = key;
            this.value = obj;
        }

        public final Key getKey$datastore_preferences_core() {
            return this.key;
        }

        public final Object getValue$datastore_preferences_core() {
            return this.value;
        }
    }

    public abstract Map<Key, Object> asMap();

    public abstract <T> boolean contains(Key key);

    public final Preferences copy(Function1 function1) {
        MutablePreferences mutablePreferences = new MutablePreferences(MapsKt__MapsKt.toMutableMap(asMap()), false);
        function1.invoke(mutablePreferences);
        mutablePreferences.freeze$datastore_preferences_core();
        return mutablePreferences;
    }

    public abstract <T> T get(Key key);

    public final MutablePreferences toMutablePreferences() {
        return new MutablePreferences(MapsKt__MapsKt.toMutableMap(asMap()), false);
    }

    public final Preferences toPreferences() {
        return new MutablePreferences(MapsKt__MapsKt.toMutableMap(asMap()), true);
    }
}
