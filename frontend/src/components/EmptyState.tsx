import React from 'react';
import { StyleSheet, Text, View } from 'react-native';
import { theme } from '../constants/theme';

export function EmptyState({ title, message }: { title: string; message: string }) {
  return (
    <View style={styles.box}>
      <Text style={styles.icon}>◌</Text>
      <Text style={styles.title}>{title}</Text>
      <Text style={styles.message}>{message}</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  box: {
    padding: 28, alignItems: 'center', justifyContent: 'center',
    backgroundColor: theme.colors.surface, borderRadius: theme.radius.large,
    borderWidth: 1, borderColor: theme.colors.border, gap: 8,
  },
  icon: { fontSize: 30, color: theme.colors.teal },
  title: { fontSize: 16, fontWeight: '700', color: theme.colors.text },
  message: { fontSize: 13, color: theme.colors.muted, textAlign: 'center' },
});
