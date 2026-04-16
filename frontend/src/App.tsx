import { useEffect } from 'react';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import { AuthProvider, useAuth } from './context/AuthContext';
import { ToastProvider, useToast } from './components/ui/toast';
import { LoadingScreen } from './components/ui/spinner';
import { ProtectedRoute } from './components/ProtectedRoute';
import { setToastHandler } from './services/api';
import { AuthPage } from './pages/AuthPage';
import { Dashboard } from './pages/Dashboard';

function ToastHandler() {
  const { showToast } = useToast();
  useEffect(() => {
    setToastHandler(showToast);
  }, [showToast]);
  return null;
}

function AuthRoute() {
  const { user, isLoading } = useAuth();

  if (isLoading) {
    return <LoadingScreen />;
  }

  if (user) {
    return <Navigate to="/dashboard" replace />;
  }

  return <AuthPage />;
}

function AppRoutes() {
  return (
    <Routes>
      <Route path="/" element={<AuthRoute />} />
      <Route
        path="/dashboard"
        element={
          <ProtectedRoute>
            <Dashboard />
          </ProtectedRoute>
        }
      />
    </Routes>
  );
}

export default function Root() {
  return (
    <BrowserRouter>
      <AuthProvider>
        <ToastProvider>
          <ToastHandler />
          <AppRoutes />
        </ToastProvider>
      </AuthProvider>
    </BrowserRouter>
  );
}
