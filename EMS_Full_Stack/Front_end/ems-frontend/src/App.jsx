import './App.css'
import EmployeeComponent from './components/EmployeeComponent'
import FooterComponenet from './components/FooterComponenet'
import HeaderComponent from './components/HeaderComponent'
import ListEmployeeComponent from './components/ListEmployeeComponent'
import {BrowserRouter, Route, Routes} from 'react-router-dom'

function App() {

  return (
    <>
      <BrowserRouter>
        <HeaderComponent />
          <Routes>
            {/* localhost:3000/ */}
            <Route path='/' element={<ListEmployeeComponent />} />
            {/* localhost:3000/employees */}
            <Route path='/employees' element={<ListEmployeeComponent />} />
            {/* localhost:3000/add-employee */}
            <Route path='/add-employee' element={ <EmployeeComponent />} />

            {/* localhost:3000/add-employee */}
            <Route path='/edit-employee/:id' element={ <EmployeeComponent />} />

            

          </Routes>
        <FooterComponenet />
      </BrowserRouter>
    </>
  )
}

export default App
