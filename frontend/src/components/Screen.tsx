import React from 'react';
import { SafeAreaView, ScrollView, StyleSheet, View, type ViewStyle } from 'react-native';
import { theme } from '../constants/theme';

interface Props {
  children: React.ReactNode;
  contentStyle?: ViewStyle;
  scroll?: boolean;
}

export function Screen({ children, contentStyle, scroll = true }: Props) {
  const content = <View style={[styles.content, contentStyle]}>{children}</View>;
  return (
    <SafeAreaView style={styles.safe}>
      {scroll ? <ScrollView contentContainerStyle={styles.scroll}>{content}</ScrollView> : content}
    </SafeAreaView>
  );
}

const styles = StyleSheet.create({
  safe: { flex: 1, backgroundColor: theme.colors.background },
  scroll: { flexGrow: 1 },
  content: { width: '100%', maxWidth: 1100, alignSelf: 'center', padding: 20, gap: 16 },
});
