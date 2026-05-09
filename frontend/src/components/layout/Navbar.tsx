
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../../context/AuthContext';
import { CheckSquare, LogOut, Shield } from 'lucide-react';
import { Button } from '../ui/Button';

export const Navbar = () => {
  const { user, logout, isAuthenticated } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <nav className="sticky top-0 z-50 w-full border-b border-slate-800 bg-slate-900/80 backdrop-blur-md">
      <div className="container mx-auto px-4 h-16 flex items-center justify-between">
        <Link to="/" className="flex items-center space-x-2 text-indigo-400 hover:text-indigo-300 transition-colors">
          <CheckSquare className="h-6 w-6" />
          <span className="font-bold text-xl tracking-tight text-white">PrimeTasks</span>
        </Link>

        <div className="flex items-center space-x-4">
          {isAuthenticated ? (
            <>
              {user?.role === 'ROLE_ADMIN' && (
                <Link to="/admin" className="text-slate-300 hover:text-white transition-colors flex items-center space-x-1">
                  <Shield className="h-4 w-4" />
                  <span className="text-sm font-medium">Admin Panel</span>
                </Link>
              )}
              <div className="flex items-center space-x-3 ml-4 pl-4 border-l border-slate-800">
                <div className="text-sm">
                  <p className="text-slate-200 font-medium leading-none">{user?.fullName}</p>
                  <p className="text-slate-500 text-xs mt-1">{user?.email}</p>
                </div>
                <Button variant="ghost" size="sm" onClick={handleLogout} className="text-slate-400 hover:text-red-400">
                  <LogOut className="h-4 w-4" />
                </Button>
              </div>
            </>
          ) : (
            <>
              <Link to="/login" className="text-sm font-medium text-slate-300 hover:text-white transition-colors">
                Sign in
              </Link>
              <Link to="/register">
                <Button size="sm">Get Started</Button>
              </Link>
            </>
          )}
        </div>
      </div>
    </nav>
  );
};
